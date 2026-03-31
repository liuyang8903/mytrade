package net.metaquotes.channels;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class CalendarItem {
    public static final byte IMPACT_NEGATIVE = 2;
    public static final byte IMPACT_POSITIVE = 1;
    public static final byte IMPACT_UNKNOWN = 0;
    public static final byte IMPORTANCE_HIGH = 3;
    public static final byte IMPORTANCE_LOW = 1;
    public static final byte IMPORTANCE_MID = 2;
    public static final byte IMPORTANCE_NONE = 0;
    public static final byte MULTIPLY_BILLIONS = 3;
    public static final byte MULTIPLY_MILLIONS = 2;
    public static final byte MULTIPLY_NO = 0;
    public static final byte MULTIPLY_THOUSANDS = 1;
    public static final byte MULTIPLY_TRILLIONS = 4;
    public static final byte TIME_MODE_DAY = 1;
    public static final byte TIME_MODE_EXACT = 0;
    public static final byte TIME_MODE_UNKNOWN = 2;
    public static final byte TIME_MODE_UNKNOWN_YET = 3;
    public static final byte UNIT_CURRENCY = 2;
    public static final byte UNIT_NONE = 0;
    public static final byte UNIT_PERCENT = 1;
    public static final byte UNIT_USD = 6;
    public static final double VAL_DIV = 1000000.0d;
    public static final long VAL_NULL = Long.MIN_VALUE;
    public static final String sEmDash = new String(Character.toChars(8212));
    public final long actual;
    public final int country;
    public final byte digits;
    public final long forecast;
    public final long id;
    public final byte impact;
    public final byte importance;
    public final byte multiply;
    public final boolean noTime;
    public final long parentId;
    public final long previous;
    public final long previousRv;
    public final long time;
    public final byte timeMode;
    public final String title;
    public final byte unit;

    public CalendarItem() {
        this(0L, 0L, "", 0L, false, (byte) 0, (byte) 0, (byte) 0, 0, 0L, 0L, 0L, 0L, (byte) 0, (byte) 0, (byte) 0);
    }

    public boolean isAllDay() {
        return this.timeMode == 1;
    }

    public boolean isExact() {
        return this.timeMode == 0;
    }

    public boolean noActual() {
        return this.actual == Long.MIN_VALUE;
    }

    public boolean noForecast() {
        return this.forecast == Long.MIN_VALUE;
    }

    public boolean noPrevious() {
        return this.previous == Long.MIN_VALUE && this.previousRv == Long.MIN_VALUE;
    }

    public CalendarItem(long j, long j2, String str, long j3, boolean z, byte b, byte b2, byte b3, int i, long j4, long j5, long j6, long j7, byte b4, byte b5, byte b6) {
        this.id = j;
        this.parentId = j2;
        this.title = str;
        this.time = j3;
        this.noTime = z;
        this.unit = b;
        this.importance = b2;
        this.multiply = b3;
        this.country = i;
        this.actual = j4;
        this.previous = j5;
        this.previousRv = j6;
        this.forecast = j7;
        this.impact = b4;
        this.timeMode = b5;
        this.digits = b6;
    }
}
