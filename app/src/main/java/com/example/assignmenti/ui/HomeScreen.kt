package com.example.assignmenti.ui

//
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.assignmenti.Data.UserX
import com.example.assignmenti.R

@Composable
fun HomeScreen(
    flashViewModal: FlashViewModal,
    modifier: Modifier = Modifier
) {
    val users by flashViewModal.userList.collectAsState()
     val Users: UserX?=users
    if (users==null) {
        Text("Loading...")
    } else {
        Column(modifier = modifier.fillMaxSize()) {

            USERPROFILE(a = Users)


        }
    }
}

@Composable
fun USERPROFILE(a: UserX?)
{
    val context=LocalContext.current
    Box(modifier = Modifier.fillMaxSize())
    {


        HeaderBackground(b = a, onSettingsClick = {
            Toast.makeText(context, "Settings", Toast.LENGTH_SHORT).show()})
        ProfileContent(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 160.dp), c = a
        )


    }

}
@Composable
fun HeaderBackground(b: UserX?,
                     onSettingsClick: () -> Unit={} ) {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
    ) {
        val path = Path().apply {
            lineTo(0f, size.height * 0.8f)
            quadraticBezierTo(
                size.width / 2,
                size.height,
                size.width,
                size.height * 0.8f
            )
            lineTo(size.width, 0f)
            close()
        }

        drawPath(
            path = path,
            brush = Brush.linearGradient(
                listOf(
                    Color(0xFF1F1C2C),
                    Color(0xFF928DAB)
                )
            )
        )
    }
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.Center) {
        Text(
            text = "${b?.username}",
            color = Color.White,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 100.dp),
            textAlign = TextAlign.Center
        )
    }

        // 🔹 Settings icon (top-right)
    Row(modifier = Modifier
        .fillMaxWidth().padding(top = 80.dp)
        .fillMaxSize(),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.Top) {
        IconButton(
            onClick = onSettingsClick,
            modifier = Modifier
                .size(60.dp)
                .padding(16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Settings",
                tint = Color.White)
        }
    }

}

@Composable
fun ProfileContent(modifier: Modifier,c: UserX?) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 180.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Profile Image
        AsyncImage(
             model = c?.avatar,
             contentDescription = null,
             modifier = Modifier
                 .size(110.dp)
                 .clip(CircleShape)
                 .border(4.dp, Color.White, CircleShape)
         )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "${c?.name}",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "${c?.location?.city}, ${c?.location?.country}",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(16.dp))

        StatsRow(p = c)
        SocialIcons(q = c)
        ProfileTabs(r = c)

        Image(painter = painterResource(R.drawable.lastimage), contentDescription = "Last Image",
            modifier = Modifier.fillMaxWidth().padding(30.dp))
    }
}




@Composable
fun StatsRow(p: UserX?) {
    Row(
        modifier = Modifier
            .padding(horizontal = 32.dp)
            .fillMaxWidth()
            .background(
                Color(0xFFF5F5F5),
                RoundedCornerShape(12.dp)
            )
            .padding(vertical = 12.dp, horizontal = 24.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        StatItem("${p?.statistics?.followers}", "Followers")
        StatItem("${p?.statistics?.following}", "Following")
    }
}

@Composable
fun StatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.Bold)
        Text(label, color = Color.Gray)
    }
}

// for opening links for insta ,facebook and website
fun openUrl(context: Context, url: String?) {


    if (url.isNullOrEmpty()) return

    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(intent)
}




@Composable
fun SocialIcons(q: UserX?) {
    val context = LocalContext.current
    Row(
        modifier = Modifier.padding(top = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        IconButton(onClick = { openUrl(context, q?.social?.website) }) {
            Icon(
                painter = painterResource(R.drawable.internet2),
                contentDescription = "Internet"
            )
        }
        IconButton(onClick = { openUrl(context, q?.social?.profiles?.getOrNull(0)?.url)}) {
            Icon(
                painter = painterResource(R.drawable.intstagram),
                contentDescription = "Instagram"
            )
        }
        IconButton(onClick =  { openUrl(context, q?.social?.profiles?.getOrNull(1)?.url)}) {
            Icon(
                painter = painterResource(R.drawable.facebook2),
                contentDescription = "Facebook"
            )
        }



    }
}

    @Composable
    fun ProfileTabs(r: UserX?) {
        Row(horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, start = 10.dp, end = 10.dp)
                .background(
                    Color(0xFFEDEAFF),
                    RoundedCornerShape(12.dp)
                )
        ) {
            TabItem("${r?.statistics?.activity?.shots} Shots", selected = true)
            TabItem("${r?.statistics?.activity?.collections} Collections", selected = false)
        }
    }



    @Composable
    fun TabItem(text: String, selected: Boolean) {
        Text(
            text = text,
            modifier = Modifier
                .padding(16.dp),
            color = if (selected) Color(0xFF6C63FF) else Color.Gray
        )
    }





