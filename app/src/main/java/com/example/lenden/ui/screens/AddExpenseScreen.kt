package com.example.lenden.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lenden.R
import com.example.lenden.ui.theme.LenDenTheme


@Composable
fun AddExpenseScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AmountRow(amount = "500.89")

            HorizontalDivider(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp))
            MultipurposeRow(title = "Category", iconId = R.drawable.outline_category_24, option = "Select")
            HorizontalDivider(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp))
            MultipurposeRow(title = "Date", iconId = R.drawable.outline_date_range_24, option = "Today")
            HorizontalDivider(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp))
            MultipurposeRow(title = "Account", iconId = R.drawable.outline_wallet_24, option = "Cash")
            HorizontalDivider(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp))
            NoteInputBox(""){

            }
            SaveButton {  }
        }

    }
}

@Composable
fun SaveButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
            .height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFE53935), // 🔥 Expense Red
            contentColor = Color.White
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 4.dp,
            pressedElevation = 6.dp
        )
    ) {
        Text(
            text = "Save Expense",
            style = MaterialTheme.typography.titleMedium
        )
    }
}



@Composable
fun MultipurposeRow(title : String, iconId: Int, option : String){


    Row(modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween)
    {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start)
        {
            Icon(
                painter = painterResource(id = iconId),
                contentDescription = "$title Icon",
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(8.dp)
            )
            Text(title)

        }
        Row(verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start)
        {
            Text(option,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = "Dropdown Icon",
                tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun NoteInputBox(
    value: String,
    modifier: Modifier = Modifier,
    maxCharLimit: Int = 100,
    label: String = "Note",
    onValueChange: (String) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = { newValue ->
                if (newValue.length <= maxCharLimit) {
                    onValueChange(newValue)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            label = { Text("Add a note (optional)") },
            placeholder = { Text(label) },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedLabelColor = MaterialTheme.colorScheme.primary,
                unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                cursorColor = MaterialTheme.colorScheme.primary
            ),
            maxLines = 4,
            singleLine = false
        )

        // Character counter
        Text(
            text = "${value.length}/$maxCharLimit",
            style = MaterialTheme.typography.bodySmall,
            color = if (value.length >= maxCharLimit) {
                MaterialTheme.colorScheme.error
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp, end = 4.dp),
            textAlign = TextAlign.End
        )
    }
}

@Composable
fun AmountRow(
    amount: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 2.dp, // subtle card feel
        color = MaterialTheme.colorScheme.background,
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Amount",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = buildAnnotatedString {
                        withStyle(
                            style = SpanStyle(
                                color = Color(0xFFE53935), // muted ₹ sign
                                fontSize = MaterialTheme.typography.bodyLarge.fontSize
                            )
                        ) {
                            append("₹ ")
                        }
                        withStyle(
                            style = SpanStyle(
                                color = Color(0xFFE53935), // 🔥 Expense Red
                                fontSize = MaterialTheme.typography.headlineSmall.fontSize
                            )
                        ) {
                            append(amount)
                        }
                    }
                )
            }
        }
    }
}



@Preview(name = "Light Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Composable
fun AddExpenseScreenLightPreview() {
    LenDenTheme {
        AddExpenseScreen()
    }
}

@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun AddExpenseScreenDarkPreview() {
    LenDenTheme {
        AddExpenseScreen()
    }
}