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
import net.luis.utils.logging.marker.LogMarker;
import net.luis.utils.logging.marker.NamedHierarchyLogMarker;
import org.apache.commons.lang3.Strings;
import org.jspecify.annotations.NonNull;

import java.util.Objects;
import java.util.Optional;

/**
 *
 * @author Luis-St
 *
 */

public record LogPatternMarkerConfig(
	@NonNull Optional<Boolean> path,
	@NonNull Optional<String> separator,
	@NonNull Optional<Casing> casing,
	@NonNull Optional<LogPatternPaddingConfig> padding,
	@NonNull Optional<LogPatternDecorationConfig> decoration
) implements LogPatternTokenConfig {
	
	public static final Codec<LogPatternMarkerConfig> CODEC = CodecBuilder.of(
		Codecs.BOOLEAN.optional().optionalFieldOf("path", Optional.empty(), LogPatternMarkerConfig::path),
		Codecs.STRING.optional().optionalFieldOf("separator", Optional.empty(), LogPatternMarkerConfig::separator),
		Codecs.enumLowerName(Casing.class).optional().optionalFieldOf("casing", Optional.empty(), LogPatternMarkerConfig::casing),
		LogPatternPaddingConfig.CODEC.optional().optionalFieldOf("padding", Optional.empty(), LogPatternMarkerConfig::padding),
		LogPatternDecorationConfig.CODEC.optional().optionalFieldOf("decoration", Optional.empty(), LogPatternMarkerConfig::decoration)
	).create(LogPatternMarkerConfig::new);
	public static final LogPatternMarkerConfig DEFAULT = new LogPatternMarkerConfig(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty());
	static final String[] ILLEGAL_CHARS = { "\n", "\r", "\t" };
	
	public LogPatternMarkerConfig {
		Objects.requireNonNull(path, "Path must not be null");
		Objects.requireNonNull(separator, "Separator must not be null");
		Objects.requireNonNull(casing, "Casing must not be null");
		Objects.requireNonNull(padding, "Padding config must not be null");
		Objects.requireNonNull(decoration, "Decoration config must not be null");
		
		if (separator.isPresent()) {
			if (path.isPresent() && !path.get()) {
				throw new LogPatternException("Separator can not be used if path is disabled");
			}
			if (separator.get().isEmpty()) {
				throw new LogPatternException("Separator must not be empty");
			}
			
			if (Strings.CI.containsAny(separator.get(), ILLEGAL_CHARS)) {
				throw new LogPatternException("Separator must not contain newline, carriage return or tab");
			}
		}
	}
	
	@Override
	public @NonNull String format(@NonNull LogEvent event, @NonNull String plainTokenContent) {
		Objects.requireNonNull(event, "Log event must not be null");
		Objects.requireNonNull(plainTokenContent, "Plain token content must not be null");
		
		return LogTokenFormatHelper.format(this.getMarkerName(event.marker()), Optional.empty(), this.padding, this.decoration);
	}
	
	private @NonNull String getMarkerName(@NonNull LogMarker marker) {
		Objects.requireNonNull(marker, "Log marker must not be null");
		
		if (marker instanceof NamedHierarchyLogMarker hierarchy) {
			if (this.path.isPresent() && !this.path.get()) {
				return hierarchy.nameSegments().getLast();
			}
			if (this.separator.isPresent()) {
				return hierarchy.name(this.separator);
			}
		}
		return marker.name();
	}
}
