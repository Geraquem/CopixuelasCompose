package com.mmfsin.copixuelascompose.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mmfsin.copixuelascompose.presentation.avqp.AvqpScreen
import com.mmfsin.copixuelascompose.presentation.core.components.setStatusBarIconsWhite
import com.mmfsin.copixuelascompose.presentation.core.navigation.NavigationAvqp
import com.mmfsin.copixuelascompose.presentation.core.navigation.NavigationMain
import com.mmfsin.copixuelascompose.presentation.core.theme.CopixuelasComposeTheme
import com.mmfsin.copixuelascompose.utils.BEDROCK_BOOL_ARGS
import com.mmfsin.copixuelascompose.utils.BEDROCK_NAV_GRAPH
import com.mmfsin.copixuelascompose.utils.BEDROCK_STR_ARGS
import com.mmfsin.copixuelascompose.utils.NAV_AVQP
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class BedRockActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()

            setStatusBarIconsWhite()

            val navGraph = intent?.getStringExtra(BEDROCK_NAV_GRAPH)
            val strArgs = intent?.getStringExtra(BEDROCK_STR_ARGS)
            val boolArgs = intent?.getBooleanExtra(BEDROCK_BOOL_ARGS, false)

            setContent {
                when (navGraph) {
                    /** Dashboard */
                    NAV_AVQP -> NavigationAvqp()

                    else -> finish()
                }
            }
        }
}