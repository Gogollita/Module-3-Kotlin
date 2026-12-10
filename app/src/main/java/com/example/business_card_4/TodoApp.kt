package com.example.business_card_4;

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp //для сбора всех зависимостей в одном месте. без него Hilt не знает откуда начтаь работу и где хранить данные
class TodoApp : Application()