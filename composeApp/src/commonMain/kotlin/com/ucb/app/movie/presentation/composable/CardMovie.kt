package com.ucb.app.movie.presentation.composable

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.ucb.app.movie.domain.model.MovieModel
import com.ucb.app.movie.presentation.state.MovieEvent

@Composable
//fun CardMovie(model: MovieModel) {
//
//    val colors = MaterialTheme.colorScheme
//
//    Card(
//        modifier = Modifier
//            .fillMaxWidth(),
//        shape = RoundedCornerShape(16.dp),
//        elevation = CardDefaults.cardElevation(6.dp)
//    ) {
//        Column {
//
//            AsyncImage(
//                model = model.pathUrl,
//                contentDescription = model.title,
//                contentScale = ContentScale.Crop,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .aspectRatio(2f / 3f) // formato poster
//            )
//
//            Column(
//                modifier = Modifier.padding(8.dp)
//            ) {
//                Text(
//                    text = model.title,
//                    style = MaterialTheme.typography.bodyMedium,
//                    fontWeight = FontWeight.SemiBold,
//                    maxLines = 2,
//                    overflow = TextOverflow.Ellipsis
//                )
//            }
//        }
//    }
//}

fun CardMovie(model: MovieModel, onEvent: (MovieEvent) -> Unit) {

    val colors = MaterialTheme.colorScheme
    var rating by remember { mutableStateOf(0) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable{onEvent(MovieEvent.OnClickPhoto(model))},
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column {

            AsyncImage(
                model = model.pathUrl,
                contentDescription = model.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(2f / 3f) // formato poster
            )
            Column(
                modifier = Modifier.padding(8.dp)
            ) {
                Row {
                    repeat(5) {index->
                        val starLevel = index + 1
                        IconButton(
                            onClick = {
                                val newRating = if (rating == starLevel) 0 else starLevel
                                rating = newRating
                                onEvent(MovieEvent.OnClickStar(newRating))
                            },
                            modifier = Modifier.size(25.dp)
                        ) {
                            Text (
                                text = "★",
                                color = if(index < rating) Color.Yellow else Color.LightGray,
                                fontSize = 25.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                Text(
                    text = model.title,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}