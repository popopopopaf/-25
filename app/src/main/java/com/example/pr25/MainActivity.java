package com.example.pr25;


import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // Константы для идентификации запросов
    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private static final int REQUEST_GALLERY = 2;

    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Находим элементы по ID
        // Переменные для элементов интерфейса
        Button btnTakePhoto = findViewById(R.id.btnTakePhoto);
        Button btnOpenGallery = findViewById(R.id.btnOpenGallery);
        imageView = findViewById(R.id.imageView);

        // Обработчик для кнопки "Сделать фото"
        btnTakePhoto.setOnClickListener(v -> takePhoto());

        // Обработчик для кнопки "Открыть галерею"
        btnOpenGallery.setOnClickListener(v -> openGallery());
    }

    // Метод для открытия камеры
    @SuppressLint("QueryPermissionsNeeded")
    private void takePhoto() {
        try {
            // Создаем Intent для системного приложения камеры
            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

            // Проверяем, есть ли приложение камеры на устройстве
            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
                // Запускаем камеру и ждем результат
                startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
            } else {
                Toast.makeText(this, "На устройстве нет приложения камеры", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Ошибка: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    // Метод для открытия галереи
    private void openGallery() {
        try {
            // Создаем Intent для просмотра изображений
            Intent galleryIntent = new Intent(Intent.ACTION_PICK);
            galleryIntent.setType("image/*");
            startActivityForResult(galleryIntent, REQUEST_GALLERY);
        } catch (Exception e) {
            Toast.makeText(this, "Ошибка при открытии галереи", Toast.LENGTH_SHORT).show();
        }
    }

    // Метод, который получает результат от камеры или галереи
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // Проверяем, что операция завершилась успешно
        if (resultCode == RESULT_OK) {
            // Если это результат от камеры
            if (requestCode == REQUEST_IMAGE_CAPTURE && data != null) {
                try {
                    // Получаем фото из данных Intent
                    Bundle extras = data.getExtras();
                    if (extras != null) {
                        Bitmap imageBitmap = (Bitmap) extras.get("data");
                        // Показываем фото в ImageView
                        imageView.setImageBitmap(imageBitmap);
                        Toast.makeText(this, "Фото сделано!", Toast.LENGTH_SHORT).show();
                    }
                } catch (Exception e) {
                    Toast.makeText(this, "Ошибка при обработке фото", Toast.LENGTH_SHORT).show();
                }
            }
            // Если это результат от галереи
            else if (requestCode == REQUEST_GALLERY && data != null) {
                try {
                    // Получаем URI выбранного изображения
                    imageView.setImageURI(data.getData());
                    Toast.makeText(this, "Изображение выбрано из галереи!", Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    Toast.makeText(this, "Ошибка при загрузке изображения", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }
}