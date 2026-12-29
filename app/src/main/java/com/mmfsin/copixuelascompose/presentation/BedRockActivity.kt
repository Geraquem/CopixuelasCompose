package com.mmfsin.copixuelascompose.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mmfsin.copixuelascompose.presentation.core.components.setStatusBarIconsWhite
import com.mmfsin.copixuelascompose.presentation.core.navigation.NavigationAvqp
import com.mmfsin.copixuelascompose.presentation.core.navigation.NavigationBottle
import com.mmfsin.copixuelascompose.presentation.core.navigation.NavigationCoin
import com.mmfsin.copixuelascompose.presentation.core.navigation.NavigationMimic
import com.mmfsin.copixuelascompose.presentation.core.navigation.NavigationPointing
import com.mmfsin.copixuelascompose.presentation.core.navigation.NavigationRather
import com.mmfsin.copixuelascompose.utils.BEDROCK_BOOL_ARGS
import com.mmfsin.copixuelascompose.utils.BEDROCK_NAV_GRAPH
import com.mmfsin.copixuelascompose.utils.BEDROCK_STR_ARGS
import com.mmfsin.copixuelascompose.utils.NAV_AVQP
import com.mmfsin.copixuelascompose.utils.NAV_BOTTLE
import com.mmfsin.copixuelascompose.utils.NAV_COIN
import com.mmfsin.copixuelascompose.utils.NAV_MIMIC
import com.mmfsin.copixuelascompose.utils.NAV_POINTING
import com.mmfsin.copixuelascompose.utils.NAV_RATHER
import com.mmfsin.copixuelascompose.utils.NAV_SUITCASE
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
                    NAV_COIN -> NavigationCoin()
                    NAV_POINTING -> NavigationPointing()
                    NAV_RATHER -> NavigationRather()
                    NAV_BOTTLE -> NavigationBottle()
                    NAV_MIMIC -> NavigationMimic()
                    NAV_SUITCASE -> {}
                    else -> finish()
                }
            }
        }
}