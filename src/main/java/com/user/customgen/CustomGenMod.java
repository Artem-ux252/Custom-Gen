package com.user.customgen;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Custom World Gen — мод, добавляющий в настройки создания мира выбор генератора:
 * «Стандартная» (ванильная) или «Мод» (своя генерация).
 *
 * Вся логика мода основана на данных (data pack), поэтому код минимальный:
 *  - data/customgen/worldgen/noise_settings/modded.json      — свои параметры рельефа;
 *  - data/customgen/worldgen/density_function/continents.json — более крупные континенты;
 *  - data/customgen/worldgen/density_function/erosion.json    — более крупные зоны эрозии;
 *  - data/customgen/worldgen/world_preset/modded.json         — свой тип мира;
 *  - data/minecraft/tags/worldgen/world_preset/normal.json    — добавляет тип в список выбора;
 *  - assets/customgen/lang/ru_ru.json                         — название типа в интерфейсе.
 */
public class CustomGenMod implements ModInitializer {
	public static final String MOD_ID = "customgen";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Custom World Gen загружен: в настройках мира доступен тип «Мод»");
	}
}
