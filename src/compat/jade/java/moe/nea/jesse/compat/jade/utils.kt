package moe.nea.jesse.compat.jade

import moe.nea.jesse.util.SBData

fun isOnMiningIsland(): Boolean =
	SBData.skyblockLocation?.hasCustomMining ?: false
