package com.example.agri


import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun Navigation (){


    val navcontroller = rememberNavController()


    NavHost(navcontroller , startDestination = "st") {


        composable("st"){
            StartPage(navcontroller)
        }

        composable("log"){
            LoginPage(navcontroller)
        }

        composable("sig"){
            SignUpPage(navcontroller)
        }

        composable("homesc"){
            HomeScreen(navcontroller)
        }


    }







}