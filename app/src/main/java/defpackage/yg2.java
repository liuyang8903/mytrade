package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class yg2 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public static /* synthetic */ yg2 b(a aVar, Object obj, String str, b bVar, g91 g91Var, int i, Object obj2) {
            if ((i & 2) != 0) {
                bVar = mh.a.a();
            }
            if ((i & 4) != 0) {
                g91Var = z4.a;
            }
            return aVar.a(obj, str, bVar, g91Var);
        }

        public final yg2 a(Object obj, String str, b bVar, g91 g91Var) {
            v11.e(obj, "<this>");
            v11.e(str, "tag");
            v11.e(bVar, "verificationMode");
            v11.e(g91Var, "logger");
            return new tw2(obj, str, bVar, g91Var);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum b {
        STRICT,
        LOG,
        QUIET
    }

    public abstract Object a();

    protected final String b(Object obj, String str) {
        v11.e(obj, "value");
        v11.e(str, "message");
        return str + " value: " + obj;
    }

    public abstract yg2 c(String str, lr0 lr0Var);
}
