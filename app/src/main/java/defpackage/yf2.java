package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class yf2 implements kk2 {
    public static final a o = new a(null);
    private final String m;
    private final Object[] n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private final void a(jk2 jk2Var, int i, Object obj) {
            if (obj == null) {
                jk2Var.O(i);
                return;
            }
            if (obj instanceof byte[]) {
                jk2Var.G(i, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                jk2Var.w(i, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                jk2Var.w(i, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                jk2Var.A(i, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                jk2Var.A(i, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                jk2Var.A(i, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                jk2Var.A(i, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                jk2Var.p(i, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                jk2Var.A(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        public final void b(jk2 jk2Var, Object[] objArr) {
            v11.e(jk2Var, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i = 0;
            while (i < length) {
                Object obj = objArr[i];
                i++;
                a(jk2Var, i, obj);
            }
        }

        private a() {
        }
    }

    public yf2(String str, Object[] objArr) {
        v11.e(str, "query");
        this.m = str;
        this.n = objArr;
    }

    @Override // defpackage.kk2
    public String a() {
        return this.m;
    }

    @Override // defpackage.kk2
    public void b(jk2 jk2Var) {
        v11.e(jk2Var, "statement");
        o.b(jk2Var, this.n);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yf2(String str) {
        this(str, null);
        v11.e(str, "query");
    }
}
