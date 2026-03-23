package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class b32 extends a32 {
    public static int a(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static long b(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static int c(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    public static long d(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static int e(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static int f(int i, w00 w00Var) {
        v11.e(w00Var, "range");
        if (!w00Var.isEmpty()) {
            return i < ((Number) w00Var.f()).intValue() ? ((Number) w00Var.f()).intValue() : i > ((Number) w00Var.h()).intValue() ? ((Number) w00Var.h()).intValue() : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + w00Var + '.');
    }

    public static long g(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    public static r11 h(int i, int i2) {
        return r11.p.a(i, i2, -1);
    }

    public static t11 i(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? t11.q.a() : new t11(i, i2 - 1);
    }
}
