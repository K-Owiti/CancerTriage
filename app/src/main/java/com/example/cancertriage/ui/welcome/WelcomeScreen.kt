package com.example.cancertriage.ui.welcome

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class HealthWorkerRole(val label: String) {
    CHV_CHP("CHV/CHP"),
    NURSE("Nurse"),
    CLINICAL_OFFICER("Clinical Officer")
}

data class WelcomeUiState(
    val practitionerName: String = "CECILIA",
    val selectedRole: HealthWorkerRole? = HealthWorkerRole.CHV_CHP,
    val hasReadNotice: Boolean = false
)

private val BrandIndigo = Color(0xFF4F46B8)
private val SoftIndigoBg = Color(0xFFEEEDFC)
private val SoftGreenBg = Color(0xFFE8F5EE)
private val DarkGreenText = Color(0xFF166534)
private val NoticeBg = Color(0xFFFEF9E7)
private val NoticeBorder = Color(0xFFF3E5AB)
private val NoticeTitleBrown = Color(0xFF78350F)
private val NoticeBodyBrown = Color(0xFF5C3A16)
private val AmberBadgeBg = Color(0xFFFDE68A)

@Composable
fun WelcomeScreen(
    uiState: WelcomeUiState,
    onRoleSelected: (HealthWorkerRole) -> Unit,
    onNoticeCheckedChange: (Boolean) -> Unit,
    onStartTriage: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.White,
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .navigationBarsPadding()
            ) {
                HorizontalDivider(color = Color(0xFFE5E7EB), thickness = 1.dp)
                Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNoticeCheckedChange(!uiState.hasReadNotice) }
                            .padding(bottom = 12.dp)
                    ) {
                        Checkbox(
                            checked = uiState.hasReadNotice,
                            onCheckedChange = onNoticeCheckedChange,
                            colors = CheckboxDefaults.colors(checkedColor = BrandIndigo)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "I've read the clinical notice.",
                            fontSize = 14.sp,
                            color = Color(0xFF1F2937)
                        )
                    }

                    Button(
                        onClick = onStartTriage,
                        enabled = uiState.hasReadNotice,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BrandIndigo,
                            disabledContainerColor = BrandIndigo.copy(alpha = 0.4f)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Text(
                            text = "Start triage",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        RightArrowIcon(
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            // App Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(BrandIndigo)
                ) {
                    Box(
                        modifier = Modifier
                            .width(22.dp)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(Color.White)
                    )
                    Box(
                        modifier = Modifier
                            .width(6.dp)
                            .height(22.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(Color.White)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "OncoTriage KE",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF111827)
                    )
                    Text(
                        text = "Offline Primary Cancer Triage Support",
                        fontSize = 13.sp,
                        color = Color(0xFF4B5563)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Status Badges
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                StatusBadge(
                    text = "100% Offline Inference",
                    dotColor = DarkGreenText,
                    textColor = DarkGreenText,
                    bgColor = SoftGreenBg
                )
                StatusBadge(
                    text = "Zero Patient PII Stored",
                    dotColor = BrandIndigo,
                    textColor = BrandIndigo,
                    bgColor = SoftIndigoBg
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Clinical Decision-Support Notice Card
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = NoticeBg,
                border = BorderStroke(1.dp, NoticeBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(AmberBadgeBg)
                        ) {
                            Text(
                                text = "!",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = NoticeTitleBrown
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Clinical Decision-Support Notice",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = NoticeTitleBrown
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "This tool assists CHVs, CHPs, Nurses, and Clinical Officers using Kenya National Cancer Screening Guidelines. It does not replace clinical judgment or provide a definitive cancer diagnosis.",
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        color = NoticeBodyBrown
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Greeting and Role Selector
            Text(
                text = "WELCOME ${uiState.practitionerName.uppercase()}",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.8.sp,
                color = Color(0xFF4B5563)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Select your role",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF111827)
                )
                Text(
                    text = "Optional",
                    fontSize = 13.sp,
                    color = Color(0xFF6B7280)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                HealthWorkerRole.entries.forEach { role ->
                    val isSelected = uiState.selectedRole == role
                    RoleChip(
                        label = role.label,
                        selected = isSelected,
                        onClick = { onRoleSelected(role) }
                    )
                }
            }
        }
    }
}

@Composable
private fun RightArrowIcon(
    tint: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val midY = size.height / 2f
        val stroke = 2.dp.toPx()
        val tipX = size.width - 2.dp.toPx()
        val wingX = size.width - 7.5.dp.toPx()
        val wingOffsetY = 5.dp.toPx()

        drawLine(
            color = tint,
            start = Offset(2.dp.toPx(), midY),
            end = Offset(tipX, midY),
            strokeWidth = stroke,
            cap = StrokeCap.Round
        )
        drawLine(
            color = tint,
            start = Offset(wingX, midY - wingOffsetY),
            end = Offset(tipX, midY),
            strokeWidth = stroke,
            cap = StrokeCap.Round
        )
        drawLine(
            color = tint,
            start = Offset(wingX, midY + wingOffsetY),
            end = Offset(tipX, midY),
            strokeWidth = stroke,
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun StatusBadge(
    text: String,
    dotColor: Color,
    textColor: Color,
    bgColor: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(CircleShape)
            .background(bgColor)
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(dotColor)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = text,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = textColor
        )
    }
}

@Composable
private fun RoleChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val borderColor = if (selected) BrandIndigo else Color(0xFFD1D5DB)
    val bgColor = if (selected) SoftIndigoBg else Color.White
    val textColor = if (selected) BrandIndigo else Color(0xFF1F2937)

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp)
    ) {
        if (selected) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(BrandIndigo)
            )
            Spacer(modifier = Modifier.width(6.dp))
        }
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = textColor
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
private fun WelcomeScreenPreview() {
    var state by remember { mutableStateOf(WelcomeUiState()) }
    MaterialTheme {
        WelcomeScreen(
            uiState = state,
            onRoleSelected = { state = state.copy(selectedRole = it) },
            onNoticeCheckedChange = { state = state.copy(hasReadNotice = it) },
            onStartTriage = {}
        )
    }
}
