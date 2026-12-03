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

package net.luis.utils.logging.formatter.pattern.token;

import net.luis.utils.logging.event.LogEvent;
import net.luis.utils.logging.formatter.LogTokenFormatter;
import net.luis.utils.logging.formatter.pattern.token.config.LogPatternTokenConfig;
import org.jspecify.annotations.NonNull;

import java.util.Objects;
import java.util.Optional;

/**
 *
 * @author Luis-St
 *
 */

public record LogPatternToken(
	@NonNull String content,
	@NonNull LogPatternTokenType type,
	@NonNull Optional<LogPatternTokenConfig> config
) {
	
	public LogPatternToken {
		Objects.requireNonNull(content, "Content must not be null");
		Objects.requireNonNull(type, "Type must not be null");
		Objects.requireNonNull(config, "Config must not be null");
	}
	
	@SuppressWarnings("unchecked")
	public <T extends LogPatternTokenConfig> @NonNull String format(@NonNull LogEvent event) {
		return ((LogTokenFormatter<T>) this.type.formatter()).format(event, (T) this.config.orElse(null), this.content);
	}
}
