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
import net.luis.utils.logging.formatter.pattern.token.config.LogPatternTokenConfig;
import net.luis.utils.logging.formatter.pattern.token.config.util.LineEnding;
import org.jspecify.annotations.NonNull;

import java.util.Objects;
import java.util.Optional;

/**
 *
 * @author Luis-St
 *
 */

public record LogPatternNewlineConfig(
	@NonNull Optional<LineEnding> style
) implements LogPatternTokenConfig {
	
	public static final Codec<LogPatternNewlineConfig> CODEC = CodecBuilder.of(
		Codecs.enumLowerName(LineEnding.class).optional().optionalFieldOf("style", Optional.empty(), LogPatternNewlineConfig::style)
	).create(LogPatternNewlineConfig::new);
	public static final LogPatternNewlineConfig DEFAULT = new LogPatternNewlineConfig(Optional.empty());
	
	public LogPatternNewlineConfig {
		Objects.requireNonNull(style, "Line ending style must not be null");
	}
	
	@Override
	public @NonNull String format(@NonNull LogEvent event, @NonNull String plainTokenContent) {
		Objects.requireNonNull(event, "Log event must not be null");
		Objects.requireNonNull(plainTokenContent, "Plain token content must not be null");
		
		return switch (this.style.orElse(LineEnding.SYSTEM)) {
			case LF -> "\n";
			case CRLF -> "\r\n";
			case SYSTEM -> System.lineSeparator();
		};
	}
}
