package com.example.notesapp.presentation.note

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.notesapp.R
import com.example.notesapp.composable.NotesTopAppBar
import com.example.notesapp.domain.model.NoteItemType
import com.example.notesapp.extension.convertToStringDateTime
import kotlinx.coroutines.launch

@Composable
fun NotesScreen(
    onAddNote: () -> Unit,
    onNoteClick: (NoteItemType.Note) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: NotesViewModel = hiltViewModel(),
) {
    val notes = viewModel.allNotes.collectAsLazyPagingItems()

    Scaffold(
        topBar = {
            NotesTopAppBar(title = R.string.app_name)
        },
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(onClick = onAddNote) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = stringResource(id = R.string.add_note),
                )
            }
        },
    ) { paddingValues ->
        NotesContent(
            notes = notes,
            onNoteClick = onNoteClick,
            onDeleteNote = { noteId ->
                viewModel.deleteNote(noteId)
            },
            modifier = Modifier.padding(paddingValues),
        )
    }
}

@Composable
private fun NotesContent(
    notes: LazyPagingItems<NoteItemType>,
    onNoteClick: (NoteItemType.Note) -> Unit,
    onDeleteNote: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = dimensionResource(id = R.dimen.horizontal_margin))
    ) {
        if (notes.loadState.refresh == LoadState.Loading) {
            // Loading state
            return
        }

        if (notes.itemCount == 0) {
            NotesEmptyContent(
                noNotesLabel = R.string.no_notes_all,
                noNotesIconRes = R.drawable.logo_no_fill,
            )
        } else {
            LazyColumn {
                items(count = notes.itemCount) { index ->
                    val note = notes[index]
                    when (note) {
                        is NoteItemType.Note -> {
                            NoteItem(
                                note = note,
                                onNoteClick = onNoteClick,
                                onDeleteNote = onDeleteNote,
                            )
                            HorizontalDivider(
                                modifier = Modifier.fillParentMaxWidth(),
                                thickness = 1.dp,
                                color = Color.Black,
                            )
                        }

                        is NoteItemType.Date -> {
                            NoteDateItem(date = note.date)
                        }

                        else -> Unit
                    }
                }
            }
        }
    }
}

@Composable
private fun NoteItem(
    note: NoteItemType.Note,
    onNoteClick: (NoteItemType.Note) -> Unit,
    onDeleteNote: (Int) -> Unit,
) {
    val coroutineScope = rememberCoroutineScope()

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = dimensionResource(id = R.dimen.horizontal_margin),
                vertical = dimensionResource(id = R.dimen.list_item_padding),
            )
            .clickable {
                onNoteClick(note)
            }
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = note.title.trim(),
                style = MaterialTheme.typography.headlineSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row {
                Text(text = note.date.convertToStringDateTime())
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = note.content.trim(),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }

        IconButton(
            onClick = {
                coroutineScope.launch {
                    onDeleteNote(note.id)
                }
            },
            modifier = Modifier
        ) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete",
                tint = Color.Red,
            )
        }
    }
}

@Composable
fun NoteDateItem(date: String) {
    Text(
        modifier = Modifier.padding(top = 8.dp),
        text = date,
        style = MaterialTheme.typography.headlineMedium,
    )
}

@Composable
private fun NotesEmptyContent(
    @StringRes noNotesLabel: Int,
    @DrawableRes noNotesIconRes: Int,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(id = noNotesIconRes),
            contentDescription = stringResource(R.string.no_notes_image_content_description),
            modifier = Modifier.size(96.dp),
        )
        Text(stringResource(id = noNotesLabel))
    }
}
