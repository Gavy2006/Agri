package com.example.agri

import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.NavigationBarItemDefaults

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.navigation.NavController
import com.example.agri.ui.theme.BottomBars.HomePage
import com.example.agri.ui.theme.BottomBars.ListPage
import com.example.agri.ui.theme.BottomBars.ProfilePage
import com.example.agri.ui.theme.BottomBars.Stats



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {

    val navlist = listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Listings", Icons.Default.List),
        NavItem("Stats", Icons.Default.Add),
        NavItem("Profile", Icons.Default.AccountCircle),
    )

    var selectedIndex by remember {
        mutableStateOf(0)
    }

    Scaffold(
        topBar = {

           TopAppBar(

                title = {
                    Text(
                        text = "AgriGrow",
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorResource(R.color.dark)
                )
            )
        },

        bottomBar = {
            NavigationBar(
                containerColor = colorResource(R.color.dark)
            ) {
                navlist.forEachIndexed { index, navitem ->
                    NavigationBarItem(
                        selected = index == selectedIndex,
                        onClick = { selectedIndex = index },
                        icon = {
                            Icon(
                                imageVector = navitem.Icon,
                                contentDescription = null,
                                tint = Color.White
                            )
                        },
                        label = {
                            Text(
                                text = navitem.label,
                                color = Color.White
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = colorResource(R.color.dark)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        bars(
            modifier = Modifier.padding(innerPadding),
            index = selectedIndex,
            navController = navController
        )
    }
}
data class NavItem(
    var label : String ,
    var Icon : ImageVector
)

@Composable
fun bars(
    modifier: Modifier = Modifier,
    index: Int,
    navController: NavController
) {
    Column(modifier = modifier) {
        when (index) {
            0 -> HomePage()
            1 -> ListPage()
            2 -> Stats()
            3 -> ProfilePage()
        }
    }
}

