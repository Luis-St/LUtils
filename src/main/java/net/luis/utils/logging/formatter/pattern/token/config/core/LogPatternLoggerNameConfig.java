/*
 * LUtils
 * Copyright (C) 2026 Luis Staudt
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */

package net.luis.utils.logging.formatter.pattern.token.config.core;

import net.luis.utils.io.codec.*;
import net.luis.utils.logging.event.LogEvent;
import net.luis.utils.logging.formatter.LogTokenFormatHelper;
import net.luis.utils.logging.formatter.pattern.LogPatternException;
import net.luis.utils.logging.formatter.pattern.token.config.LogPatternTokenConfig;
import net.luis.utils.logging.formatter.pattern.token.config.base.LogPatternDecorationConfig;
import net.luis.utils.logging.formatter.pattern.token.config.base.LogPatternPaddingConfig;
import net.luis.utils.logging.formatter.pattern.token.config.util.Casing;
import org.jspecify.annotations.NonNull;

import java.util.*;

/**
 *
 * @author Luis-St
 *
 */

public record LogPatternLoggerNameConfig(
	@NonNull Optional<Integer> segments,
	@NonNull Optional<Casing> casing,
	@NonNull Optional<LogPatternPaddingConfig> padding,
	@NonNull Optional<LogPatternDecorationConfig> decoration
) implements LogPatternTokenConfig {
	
	public static final Codec<LogPatternLoggerNameConfig> CODEC = CodecBuilder.of(
		Codecs.INTEGER.optional().optionalFieldOf("segments", Optional.empty(), LogPatternLoggerNameConfig::segments),
		Codecs.enumLowerName(Casing.class).optional().optionalFieldOf("casing", Optional.empty(), LogPatternLoggerNameConfig::casing),
		LogPatternPaddingConfig.CODEC.optional().optionalFieldOf("padding", Optional.empty(), LogPatternLoggerNameConfig::padding),
		LogPatternDecorationConfig.CODEC.optional().optionalFieldOf("decoration", Optional.empty(), LogPatternLoggerNameConfig::decoration)
	).create(LogPatternLoggerNameConfig::new);
	public static final LogPatternLoggerNameConfig DEFAULT = new LogPatternLoggerNameConfig(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty());
	
	public LogPatternLoggerNameConfig {
		Objects.requireNonNull(segments, "Segments must not be null");
		Objects.requireNonNull(casing, "Casing must not be null");
		Objects.requireNonNull(padding, "Padding config must not be null");
		Objects.requireNonNull(decoration, "Decoration config must not be null");
		
		if (segments.isPresent() && segments.get() < 0) {
			throw new LogPatternException("Segments must not be negative");
		}
	}
	
	@Override
	public @NonNull String format(@NonNull LogEvent event, @NonNull String plainTokenContent) {
		Objects.requireNonNull(event, "Log event must not be null");
		Objects.requireNonNull(plainTokenContent, "Plain token content must not be null");
		
		String result = event.loggerName();
		if (this.segments.isPresent()) {
			List<String> parts = Arrays.asList(result.split("\\."));
			
			int segments = this.segments.get();
			if (parts.size() > segments) {
				result = String.join(".", parts.subList(parts.size() - segments, parts.size()));
			}
		}
		return LogTokenFormatHelper.format(result, this.casing, this.padding, this.decoration);
	}
}
