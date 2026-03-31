package defpackage;

import defpackage.rs1;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ts1 {
    public static final a b = new a(null);
    private static final Map c = new LinkedHashMap();
    private final Map a = new LinkedHashMap();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final String a(Class cls) {
            k61.e(cls, "navigatorClass");
            String str = (String) ts1.c.get(cls);
            if (str == null) {
                rs1.b bVar = (rs1.b) cls.getAnnotation(rs1.b.class);
                str = bVar != null ? bVar.value() : null;
                if (!b(str)) {
                    throw new IllegalArgumentException(("No @Navigator.Name annotation found for " + cls.getSimpleName()).toString());
                }
                ts1.c.put(cls, str);
            }
            k61.b(str);
            return str;
        }

        public final boolean b(String str) {
            return str != null && str.length() > 0;
        }

        private a() {
        }
    }

    public final rs1 b(rs1 rs1Var) {
        k61.e(rs1Var, "navigator");
        return c(b.a(rs1Var.getClass()), rs1Var);
    }

    public rs1 c(String str, rs1 rs1Var) {
        k61.e(str, "name");
        k61.e(rs1Var, "navigator");
        if (!b.b(str)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        rs1 rs1Var2 = (rs1) this.a.get(str);
        if (k61.a(rs1Var2, rs1Var)) {
            return rs1Var;
        }
        boolean z = false;
        if (rs1Var2 != null && rs1Var2.e()) {
            z = true;
        }
        if (z) {
            throw new IllegalStateException(("Navigator " + rs1Var + " is replacing an already attached " + rs1Var2).toString());
        }
        if (!rs1Var.e()) {
            return (rs1) this.a.put(str, rs1Var);
        }
        throw new IllegalStateException(("Navigator " + rs1Var + " is already attached to another NavController").toString());
    }

    public rs1 d(String str) {
        k61.e(str, "name");
        if (!b.b(str)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        rs1 rs1Var = (rs1) this.a.get(str);
        if (rs1Var != null) {
            return rs1Var;
        }
        throw new IllegalStateException("Could not find Navigator with name \"" + str + "\". You must call NavController.addNavigator() for each navigation type.");
    }

    public final Map e() {
        return lh1.q(this.a);
    }
}
