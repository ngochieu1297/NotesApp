package com.example.notesapp.presentation.add_edit_note

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.notesapp.R
import com.example.notesapp.composable.NotesTopAppBar
import kotlinx.coroutines.flow.collectLatest

@Composable
fun AddEditNoteScreen(
    @StringRes topBarTitle: Int,
    onTaskUpdate: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AddEditNoteViewModel = hiltViewModel(),
) {
    val titleString by viewModel.titleString.collectAsStateWithLifecycle()
    val contentString by viewModel.contentString.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.events.collectLatest {
            onTaskUpdate()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { NotesTopAppBar(title = topBarTitle) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    viewModel.insertOrUpdateNote()
                }
            ) {
                Icon(
                    imageVector = Icons.Filled.Done,
                    contentDescription = stringResource(id = R.string.cd_save_note),
                )
            }
        }
    ) { paddingValues ->
        AddEditTaskContent(
            title = titleString,
            description = contentString,
            onTitleChanged = {
                viewModel.updateTitleString(it)
            },
            onDescriptionChanged = {
                viewModel.updateContentString(it)
            },
            modifier = Modifier.padding(paddingValues)
        )
    }
}

@Composable
private fun AddEditTaskContent(
    title: String,
    description: String,
    onTitleChanged: (String) -> Unit,
    onDescriptionChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(all = dimensionResource(id = R.dimen.horizontal_margin))
            .verticalScroll(rememberScrollState())
    ) {
        OutlinedTextField(
            value = title,
            modifier = Modifier.fillMaxWidth(),
            onValueChange = onTitleChanged,
            placeholder = {
                Text(
                    text = stringResource(id = R.string.title_hint),
                    style = MaterialTheme.typography.headlineLarge,
                )
            },
            textStyle = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
            maxLines = 1,
        )
        Spacer(modifier = Modifier.height(24.dp))
        OutlinedTextField(
            value = description,
            onValueChange = onDescriptionChanged,
            placeholder = { Text(stringResource(id = R.string.description_hint)) },
            modifier = Modifier
                .height(350.dp)
                .fillMaxWidth(),
        )
    }
}
