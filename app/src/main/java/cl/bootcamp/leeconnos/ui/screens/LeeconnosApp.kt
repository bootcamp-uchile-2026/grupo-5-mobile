package cl.bootcamp.leeconnos.ui.screens

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import cl.bootcamp.leeconnos.ui.components.bottombar.AppBottomBar
import cl.bootcamp.leeconnos.ui.screens.screendata.ScreenRoutes
import cl.bootcamp.leeconnos.ui.screens.screendata.SecondaryRoutes
import cl.bootcamp.leeconnos.viewmodel.CheckoutViewModel
import cl.bootcamp.leeconnos.viewmodel.MainViewModel
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun LeeconnosApp(
    mainViewModel: MainViewModel
) {

    val navController = rememberNavController()

    val onNavigateBottomBar: (String) -> Unit = { rutaDestino ->

        val pantallaEnum = ScreenRoutes.entries.find { it.route == rutaDestino }
        val rutaNavegacion = pantallaEnum?.graph ?: rutaDestino

        navController.navigate(rutaNavegacion) {

            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }

            launchSingleTop = true
            restoreState = true
        }
    }


    val estaLogueado by mainViewModel.estaLogueado.collectAsState()

    if (estaLogueado == null) {
        return
    }

    //Sincronizamos al entrar a la aplicación
    LaunchedEffect(estaLogueado) {
        if (estaLogueado == true) {
            mainViewModel.sincronizarCarrito()
            mainViewModel.sincronizarListaDeseados()
        }
    }

    val rutaInicial = if (estaLogueado == true) ScreenRoutes.HOME.graph else "graph_login"

    NavHost(
        navController = navController,
        startDestination = rutaInicial,
        modifier = Modifier
            .fillMaxSize(),

        enterTransition = {

            val rutaOrigen = initialState.destination.route ?: ""
            val rutaDestino = targetState.destination.route ?: ""

            val esOrigenPrincipal = ScreenRoutes.entries.any { it.route == rutaOrigen } || rutaOrigen.contains("catalogo")
            val esDestinoPrincipal = ScreenRoutes.entries.any { it.route == rutaDestino } || rutaDestino.contains("catalogo")

            if (esOrigenPrincipal && esDestinoPrincipal) {
                fadeIn(animationSpec = tween(300))

            } else {
                slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(300))
            }
        },

        exitTransition = {

            val rutaOrigen = initialState.destination.route ?: ""
            val rutaDestino = targetState.destination.route ?: ""

            val esOrigenPrincipal = ScreenRoutes.entries.any { it.route == rutaOrigen } || rutaOrigen.contains("catalogo")
            val esDestinoPrincipal = ScreenRoutes.entries.any { it.route == rutaDestino } || rutaDestino.contains("catalogo")

            if (esOrigenPrincipal && esDestinoPrincipal) {
                fadeOut(animationSpec = tween(300))

            } else {
                slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(300))
            }
        },

        popEnterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(300)
            )
        },

        popExitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(300)
            )
        }
    ) {

        navigation(
            startDestination = SecondaryRoutes.BienvenidaScreen.route,
            route = SecondaryRoutes.BienvenidaScreen.graph!! 
        ) {

            composable(SecondaryRoutes.BienvenidaScreen.route) {
                BienvenidaScreen(
                    onNavigateToLogin = {
                        navController.navigate(SecondaryRoutes.LoginScreen.route + "/login")
                    },
                    onNavigateToRegistro = {
                        navController.navigate(SecondaryRoutes.LoginScreen.route + "/registro")
                    }
                )
            }

            composable(
                route = SecondaryRoutes.LoginScreen.route + "/{tipoAuth}",
                arguments = listOf(navArgument("tipoAuth") { type = NavType.StringType })
            ) { backStackEntry ->

                val tipoAuth = backStackEntry.arguments?.getString("tipoAuth") ?: "login"

                LoginScreen(
                    tipo = tipoAuth,
                    onNavigateBack = {
                        navController.popBackStack()
                    },
                    onLoginExitoso = {

                        navController.navigate(SecondaryRoutes.OnboardHome.route)
                    }
                )
            }

            composable(SecondaryRoutes.OnboardHome.route) {
                OnboardHome(
                    onNavigateToHome = {
                        navController.navigate("graph_home") {
                            //Borra de la pila las pantallas de login
                            popUpTo(navController.graph.id) {
                                inclusive = true
                            }

                            launchSingleTop
                        }
                    }
                )
            }
        }

        navigation(
            startDestination = ScreenRoutes.HOME.route,
            route = ScreenRoutes.HOME.graph
        ) {

            composable(ScreenRoutes.HOME.route) {
                HomeScreen(
                    mainViewModel = mainViewModel,
                    onNavigateBottomBar = onNavigateBottomBar,
                    onNavigateTo = { ruta ->
                        navController.navigate(ruta)
                    }
                )
            }
        }

        navigation(
            startDestination = ScreenRoutes.GENEROS.route,
            route = ScreenRoutes.GENEROS.graph
        ) {
            composable(ScreenRoutes.GENEROS.route) {
                GenerosScreen(
                    mainViewModel = mainViewModel,
                    onNavigateBottomBar = onNavigateBottomBar,
                    onNavigateTopBar = { destino ->
                        navController.navigate(destino)
                    },
                    onNavigateToCatalogo = { parametros ->
                        navController.navigate(SecondaryRoutes.Catalogo.route + "/$parametros")
                    }
                )
            }

            composable(
                route = SecondaryRoutes.Catalogo.route + "/{genero}/{categoria}",
                arguments = listOf(
                    navArgument("genero") { type = NavType.StringType },
                    navArgument("categoria") { type = NavType.StringType }
                )

            ) { backStackEntry ->

                val genero = backStackEntry.arguments?.getString("genero") ?: ""
                val categoria = backStackEntry.arguments?.getString("categoria") ?: ""

                CatalogoScreen(
                    mainViewModel = mainViewModel,
                    genero = genero,
                    categoria = categoria,
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateBottomBar = onNavigateBottomBar,
                    onNavigateTo = { ruta ->
                        navController.navigate(ruta)
                    }
                )
            }
        }


        navigation(
            startDestination = SecondaryRoutes.Carrito.route,
            route = SecondaryRoutes.Carrito.graph!! //No pueden ser null ya que están hardcodeados en enum
        ) {

            composable(SecondaryRoutes.Carrito.route) {

                //Sincronizamos el carrito al entrar a la pantalla
                LaunchedEffect(Unit) {
                    mainViewModel.sincronizarCarrito()
                }

                CarritoScreen(
                    mainViewModel = mainViewModel,
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateTo = { ruta ->
                        navController.navigate(ruta)
                    }
                )
            }
        }

        composable(SecondaryRoutes.ListaDeseados.route) {

            //Sincronizamos la lista de deseados al entrar a la pantalla
            LaunchedEffect(Unit) {
                mainViewModel.sincronizarListaDeseados()
            }

            ListaDeseadosScreen(
                mainViewModel = mainViewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateTo = { ruta ->
                    navController.navigate(ruta)
                }
            )
        }

        navigation(
            startDestination = SecondaryRoutes.FichaLibro.route,
            route = SecondaryRoutes.FichaLibro.graph!! 
        ) {

            composable(SecondaryRoutes.FichaLibro.route) {
                FichaLibroScreen(
                    mainViewModel = mainViewModel,
                    onNavigateTo = { ruta ->
                        navController.navigate(ruta)
                    },
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(
                route = SecondaryRoutes.Resenas.route + "/{libroId}",
                arguments = listOf(navArgument("libroId") { type = NavType.StringType })
            ) {
                ResenasScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }


        navigation(
            startDestination = SecondaryRoutes.ConfirmacionCompra.route,
            route = SecondaryRoutes.ConfirmacionCompra.graph!! 
        ) {


            composable(SecondaryRoutes.ConfirmacionCompra.route) { backStackEntry ->

                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("graph_checkout")
                }

                val checkoutViewModel: CheckoutViewModel = koinViewModel(viewModelStoreOwner = parentEntry)

                ConfirmacionCompraScreen(
                    checkoutViewModel = checkoutViewModel,
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateTo = { ruta ->
                        navController.navigate(ruta)
                    },
                    onPagarClick = {

                        mainViewModel.vaciarCarrito()

                        navController.navigate(SecondaryRoutes.ResultadoTransaccion.route + "/true")
                    }
                )
            }

            composable(SecondaryRoutes.AgregarDireccion.route) { backStackEntry ->

                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("graph_checkout")
                }

                val checkoutViewModel: CheckoutViewModel = koinViewModel(viewModelStoreOwner = parentEntry)

                AgregarDireccionScreen(
                    checkoutViewModel = checkoutViewModel,
                    onNavigateBack = { navController.popBackStack() },
                )
            }

            composable(SecondaryRoutes.AgregarTarjeta.route) { backStackEntry ->

                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("graph_checkout")
                }

                val checkoutViewModel: CheckoutViewModel = koinViewModel(viewModelStoreOwner = parentEntry)

                AgregarTarjetaScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onAgregarClick = {}
                )
            }

            composable(
                route = SecondaryRoutes.ResultadoTransaccion.route + "/{esExito}",
                arguments = listOf(navArgument("esExito") { type = NavType.StringType })
            ) { backStackEntry ->

                val esExitoString = backStackEntry.arguments?.getString("esExito")
                val esExito = esExitoString == "true"

                ResultadoTransaccionScreen(
                    esExito = esExito,
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateToHome = {

                        navController.navigate("graph_home") {

                            popUpTo(navController.graph.id) {
                                inclusive = true
                            }

                            launchSingleTop
                        }
                    }
                )
            }
        }


        //Pendientes sin Wireframe
        navigation(
            startDestination = ScreenRoutes.DESCUBRE.route,
            route = ScreenRoutes.DESCUBRE.graph
        ) {
            composable(ScreenRoutes.DESCUBRE.route) {
                DescubreScreen(
                    onNavigateBottomBar = onNavigateBottomBar,
                )
            }

            composable(SecondaryRoutes.FichaLibrero.route) {
                //Ficha librero
            }
        }

        navigation(
            startDestination = ScreenRoutes.COMUNIDAD.route,
            route = ScreenRoutes.COMUNIDAD.graph
        ) {
            composable(ScreenRoutes.COMUNIDAD.route) {
                ComunidadScreen(
                    onNavigateBottomBar = onNavigateBottomBar,
                )
            }
        }

        navigation(
            startDestination = ScreenRoutes.MI_CUENTA.route,
            route = ScreenRoutes.MI_CUENTA.graph
        ) {

            composable(ScreenRoutes.MI_CUENTA.route) {
                MiCuentaScreen(
                    mainViewModel = mainViewModel,
                    onNavigateBottomBar = onNavigateBottomBar,
                )
            }

            composable(SecondaryRoutes.MiPerfil.route) {
                //MiPerfilScreen
            }
            composable(SecondaryRoutes.HistorialCompras.route) {
                //HistorialComprasScreen
            }
            composable(SecondaryRoutes.MiBiblioteca.route) {
                //MiBibliotecaScreen
            }
            composable(SecondaryRoutes.MisResenas.route) {
                //MisResenasScreen
            }
            composable(SecondaryRoutes.MisConsultas.route) {
                //MisConsultasScreen
            }
            composable(SecondaryRoutes.Configuracion.route) {
                //ConfiguracionScreen
            }
            composable(SecondaryRoutes.Ayuda.route) {
                //AyudaScreen
            }
        }
    }
}
