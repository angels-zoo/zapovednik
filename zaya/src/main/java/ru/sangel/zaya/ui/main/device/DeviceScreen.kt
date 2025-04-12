package ru.sangel.zaya.ui.main.device

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.components.main.device.DeviceComponent
import ru.sangel.zaya.ui.components.SangelButtonWideGreen
import ru.sangel.zaya.ui.main.sos.common.SliderButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SosScreen(component: DeviceComponent) {
    val model by component.model.subscribeAsState()

    var sosState = model.sosState

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.sos_call),
                        style = SangelTheme.textStyles.header,
                        modifier = Modifier.padding(start = 28.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SangelTheme.colors.majorWhite
                )
            )
        },
        containerColor = SangelTheme.colors.majorWhite,
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
        ) {
            Spacer(modifier = Modifier.height(26.dp))
            SliderButton(
                sosState = sosState,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp),
                onSlideToEnd = {
                    if (!model.isEventCreated)
                        component.createNewEvent(calledSecurityGroup = true, calledUsers = false) },
                onCancelClicked = component::stopEvent,
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.sos_call_gbr_info),
                style = SangelTheme.textStyles.forComments,
                color = SangelTheme.colors.greySymbols,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp)
            )
            Spacer(modifier = Modifier.height(26.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .padding(horizontal = 22.dp)
                    .clip(RoundedCornerShape(1.dp))
                    .background(SangelTheme.colors.greyDark)
            )
            Spacer(modifier = Modifier.height(26.dp))
            SangelButtonWideGreen(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp),
                enabled = true,
                onClick = { component.createNewEvent(calledSecurityGroup = false, calledUsers = true) },
                content = {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 28.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Image(
                            modifier = Modifier.size(28.dp),
                            painter = painterResource(id = R.drawable.ic_location),
                            contentDescription = "",
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = stringResource(id = R.string.send_sos_message),
                            style = SangelTheme.textStyles.bodyTxt,
                            color = SangelTheme.colors.majorWhite
                        )
                    }
                }
            )
            Spacer(modifier = Modifier.height(26.dp))
            Text(
                text = stringResource(R.string.sos_call_users_info),
                style = SangelTheme.textStyles.forComments,
                color = SangelTheme.colors.greySymbols,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp)
            )
        }
    }
}