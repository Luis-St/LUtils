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

package net.luis.utils.logging.formatter;

import net.luis.utils.logging.event.*;
import net.luis.utils.logging.formatter.pattern.LogPattern;
import net.luis.utils.logging.formatter.pattern.token.LogPatternToken;
import org.jspecify.annotations.NonNull;

import java.util.Objects;

/**
 *
 * @author Luis-St
 *
 */

public class LogPatternFormatter implements LogFormatter {
	
	private final LogPattern pattern;
	
	protected LogPatternFormatter(@NonNull LogPattern pattern) {
		this.pattern = Objects.requireNonNull(pattern, "Log pattern must not be null");
	}
	
	@Override
	public @NonNull FormattedLogEvent format(@NonNull LogEvent event) {
		Objects.requireNonNull(event, "Log event must not be null");
		
		StringBuilder formatted = new StringBuilder();
		for (LogPatternToken token : this.pattern.tokens()) {
			try {
				formatted.append(token.format(event));
			} catch (RuntimeException e) {
				throw new LogFormatException(
					"Failed to formate log event, token '" + token.content() + "' in pattern '" + this.pattern.rawPattern() + "' threw an exception during formatting", e
				);
			}
		}
		return new FormattedLogEventRecord(event, formatted.toString());
	}
}
