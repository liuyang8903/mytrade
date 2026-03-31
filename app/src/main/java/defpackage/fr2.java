package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class fr2 implements kw2 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private final void a(jw2 jw2Var, int i, Object obj) {
            if (obj == null) {
                jw2Var.f(i);
                return;
            }
            if (obj instanceof byte[]) {
                jw2Var.d(i, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                jw2Var.C(i, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                jw2Var.C(i, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                jw2Var.a(i, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                jw2Var.a(i, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                jw2Var.a(i, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                jw2Var.a(i, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                jw2Var.s(i, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                jw2Var.a(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        public final void b(jw2 jw2Var, Object[] objArr) {
            k61.e(jw2Var, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i = 0;
            while (i < length) {
                Object obj = objArr[i];
                i++;
                a(jw2Var, i, obj);
            }
        }

        private a() {
        }
    }
}
