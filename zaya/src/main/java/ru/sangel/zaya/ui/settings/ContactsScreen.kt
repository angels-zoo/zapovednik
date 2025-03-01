package ru.sangel.zaya.ui.settings

import android.Manifest.permission.READ_CONTACTS
import android.content.pm.PackageManager
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import ru.sangel.zaya.R
import ru.sangel.zaya.ui.components.ContactCard
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.presentation.components.main.settings.contacts.ContactUiEntity
import ru.sangel.zaya.presentation.components.main.settings.contacts.ContactsComponent
import ru.sangel.zaya.ui.components.SangelTextField

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun ContactsScreen(component: ContactsComponent) {

    val model by component.model.subscribeAsState()

    val contactPermission = rememberPermissionState(permission = READ_CONTACTS)
    if (!contactPermission.status.isGranted) {
        LaunchedEffect(Unit) {
            contactPermission.launchPermissionRequest()
        }
    }
    if (ContextCompat.checkSelfPermission(LocalContext.current, READ_CONTACTS)
        != PackageManager.PERMISSION_GRANTED
    ) return
    LaunchedEffect(Unit) {
        component.initContacts()
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 22.dp, end = 22.dp),
    ) {
        SangelTextField(
            text = model.query,
            onTextChange = component::editQuery,
            placeholderText = stringResource(R.string.search),
            placeholderIcon = Icons.Outlined.Search
        )
        LazyColumn {
            item {
                FavContactsTextsItem(model.favContacts)
            }
            items(model.favContacts) {
                ContactCard(
                    name = it.name,
                    checked = true,
                    onClick = { component.deleteContact(it) },
                )
            }
            item {
                Spacer(modifier = Modifier.size(32.dp))
            }
            if (model.contacts.isNotEmpty()) {
                items(model.contacts) {
                    ContactCard(
                        name = it.name,
                        checked = it.favorite,
                        onClick = { component.addContact(it) },
                    )
                }
            }
        }
    }
}

@Composable
private fun FavContactsTextsItem(favContacts: List<ContactUiEntity>) {
    Column(modifier = Modifier.padding(top = 16.dp)) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = SangelTheme.colors.majorGreen
            )
            Text(
                text = stringResource(R.string.fav_contacts),
                style = SangelTheme.textStyles.subtitle
            )
        }
        HorizontalDivider(thickness = 2.dp, modifier = Modifier.padding(top = 8.dp))
        AnimatedVisibility(visible = favContacts.isEmpty()) {
            Column(
                verticalArrangement = Arrangement.spacedBy(24.dp),
                modifier = Modifier.padding(top = 24.dp)
            ) {
                Text(
                    text = stringResource(R.string.no_fav_contacts),
                    style = SangelTheme.textStyles.minorTxt,
                    color = SangelTheme.colors.majorBlack
                )
                Text(text = stringResource(R.string.choose_fav_contacts))
            }
        }
    }
}

@Preview
@Composable
private fun PreviewContactsScreen() {
    SangelTheme {
        ContactsScreen(
            object : ContactsComponent {
                override val model: Value<ContactsComponent.Model> = MutableValue(
                    ContactsComponent.Model(
                        favContacts = listOf(
                            ContactUiEntity(0, "123", "", true),
                            ContactUiEntity(0, "123", "", true),
                            ContactUiEntity(0, "123", "", true),
                        ),
                        contacts = listOf(
                            ContactUiEntity(0, "123", "", true),
                            ContactUiEntity(0, "123", "", true),
                            ContactUiEntity(0, "123", "", true),
                        )
                    )
                )

                override fun initContacts() {}
                override fun editQuery(query: String) {}
                override fun addContact(contact: ContactUiEntity) {}
                override fun deleteContact(contact: ContactUiEntity) {}
                override fun sendContactsList() {}
            },
        )
    }
}
