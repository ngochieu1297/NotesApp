package com.example.notesapp.presentation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.notesapp.R
import com.example.notesapp.presentation.add_edit_note.AddEditNoteScreen
import com.example.notesapp.presentation.note.NotesScreen

@Composable
fun NotesNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = NotesRoute.Home,
        modifier = modifier,
    ) {
        composable<NotesRoute.Home>(
            enterTransition = { fadeIn(animationSpec = tween(durationMillis = 300)) },
            exitTransition = { fadeOut(animationSpec = tween(durationMillis = 300)) },
        ) {
            NotesScreen(
                onAddNote = {
                    navController.navigate(
                        route = NotesRoute.AddEdit(
                            title = "",
                            content = "",
                            noteId = null,
                        )
                    )
                },
                onNoteClick = { note ->
                    navController.navigate(
                        route = NotesRoute.AddEdit(
                            title = note.title,
                            content = note.content,
                            noteId = note.id,
                        ),
                    )
                },
            )
        }
        composable<NotesRoute.AddEdit>(
            enterTransition = { fadeIn(animationSpec = tween(durationMillis = 300)) },
            exitTransition = { fadeOut(animationSpec = tween(durationMillis = 300)) },
            popEnterTransition = { fadeIn(animationSpec = tween(durationMillis = 300)) },
            popExitTransition = { fadeOut(animationSpec = tween(durationMillis = 300)) },
        ) { backStackEntry ->
            val noteId = backStackEntry.savedStateHandle.get<Int>("noteId")
            AddEditNoteScreen(
                topBarTitle = if (noteId == null || noteId == 0) {
                    R.string.add_note
                } else {
                    R.string.edit_note
                },
                onTaskUpdate = {
                    navController.popBackStack()
                },
            )
        }
    }
}
