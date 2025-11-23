package com.example.randomchoiceapplication.View

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import com.example.randomchoiceapplication.Model.Item
import com.example.randomchoiceapplication.R
import com.example.randomchoiceapplication.ViewModel.MainActivityVM
import com.example.randomchoiceapplication.ui.theme.RandomChoiceApplicationTheme
import javax.xml.transform.Source

class MainActivity : ComponentActivity() {
    private val view_mode_instanse: MainActivityVM = MainActivityVM();

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RandomChoiceApplicationTheme {
                UiConstructor()
            }
        }
    }

    @Composable
    public fun UiConstructor(){
        Column(
            modifier = Modifier
                .systemBarsPadding()
                .fillMaxSize()
        ) {
            Widgets.WindowTitle("Список предметов")
            VerticalLayout(
                vm_instance = view_mode_instanse
            )
            BottomElementsBlock(
                vm_instance = view_mode_instanse
            )
        }
    }
    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        RandomChoiceApplicationTheme {
            UiConstructor()
        }
    }
}

@Composable
fun VerticalLayout(
    vm_instance: MainActivityVM
){
    // Область прокрутки
    LazyColumn(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.5f)
    ) {
        items(vm_instance.items) { item ->
            Surface {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth(0.98f)
                        .border(width = 5.dp, color = if (item.name == vm_instance.get_item_name()){
                            Color.Green
                        } else {
                            Color.Transparent
                        }, shape = RoundedCornerShape(12.dp))
                        .background(color = Color.LightGray,
                            shape = RoundedCornerShape(12.dp))) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth(0.7f)
                    ) {
                        Widgets.CardTitleText(
                            t_data = item.name
                        )
                        Widgets.CardDescriptionText(
                            t_data = item.description
                        )
                    }

                    ElevatedButton(
                        colors = ButtonColors(containerColor = Color.Red,
                            contentColor = Color.White,
                            disabledContainerColor = Color.DarkGray,
                            disabledContentColor = Color.White),
                        onClick = {
                            println(vm_instance.get_item_name())
                            vm_instance.delete_element(item.name)
                        }
                    ) {
                        Text("Удалить")
                    }
                }
            }
            Spacer(
                modifier = Modifier
                    .height(20.dp)
            )
        }

    }
}

@Composable
fun BottomElementsBlock(
    vm_instance: MainActivityVM
){
    val context = LocalContext.current
    var user_item_name_input by remember { mutableStateOf("") }
    var user_item_description_input by remember { mutableStateOf("") }

    var choosen_item_name by remember { mutableStateOf("Еще ничего не выбрали!") }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom,
        modifier = Modifier
            .padding(top=10.dp)
            .fillMaxWidth()
    ) {
        TextField(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(0.9f),
            value = user_item_name_input,
            label = { Text(text = "Название предмета") },
            placeholder = { Text(text = "Введите название") },
            onValueChange = { it ->
                user_item_name_input = it
            }
        )
        TextField(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(0.9f),
            value = user_item_description_input,
            label = { Text(text = "Описание предмета") },
            placeholder = { Text(text = "Введите краткое описание") },
            onValueChange = { it ->
                user_item_description_input = it
            }
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Button(

                shape = RectangleShape,
                colors = ButtonColors(
                    contentColor = Color.White,
                    containerColor = Color.Black,
                    disabledContainerColor = Color.DarkGray,
                    disabledContentColor = Color.LightGray
                ),
                onClick = {
                    if (user_item_name_input.length != 0 &&
                        user_item_description_input.length != 0){
                        vm_instance.add_item(
                            item_model = Item(
                                id = vm_instance.item_count,
                                name = user_item_name_input,
                                description = user_item_description_input
                            )
                        )
                    } else {
                        Toast.makeText(context, "Поля пустые", Toast.LENGTH_SHORT).show()
                    }
                }
            ) {
                Text(
                    text="Добавить"
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Button(
                shape = RectangleShape,
                colors = ButtonColors(
                    contentColor = Color.White,
                    containerColor = Color.Black,
                    disabledContainerColor = Color.DarkGray,
                    disabledContentColor = Color.LightGray
                ),
                onClick = {
                    val item_element = vm_instance.choose_element()
                    choosen_item_name = if(item_element != null){
                        "Выбран: ${item_element.name}"
                    } else {
                        "Список пуст!"
                    }
                }
            ) {
                Text(
                    text="Выбрать"
                )
            }
        }

        Text(
            modifier = Modifier
                .padding(10.dp),
            text = choosen_item_name,
            fontSize = stringResource(R.string.card_title_text_size).toInt().sp,
            textAlign = TextAlign.Center,
        )
    }
}
