package defpackage;

import defpackage.fm1;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class hm1 {
    public static final a b = new a(null);
    private static final Map c = new LinkedHashMap();
    private final Map a = new LinkedHashMap();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final String a(Class cls) {
            v11.e(cls, "navigatorClass");
            String str = (String) hm1.c.get(cls);
            if (str == null) {
                fm1.b bVar = (fm1.b) cls.getAnnotation(fm1.b.class);
                str = bVar != null ? bVar.value() : null;
                if (!b(str)) {
                    throw new IllegalArgumentException(("No @Navigator.Name annotation found for " + cls.getSimpleName()).toString());
                }
                hm1.c.put(cls, str);
            }
            v11.b(str);
            return str;
        }

        public final boolean b(String str) {
            return str != null && str.length() > 0;
        }

        private a() {
        }
    }

    public final fm1 b(fm1 fm1Var) {
        v11.e(fm1Var, "navigator");
        return c(b.a(fm1Var.getClass()), fm1Var);
    }

    public fm1 c(String str, fm1 fm1Var) {
        v11.e(str, "name");
        v11.e(fm1Var, "navigator");
        if (!b.b(str)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        fm1 fm1Var2 = (fm1) this.a.get(str);
        if (v11.a(fm1Var2, fm1Var)) {
            return fm1Var;
        }
        boolean z = false;
        if (fm1Var2 != null && fm1Var2.e()) {
            z = true;
        }
        if (z) {
            throw new IllegalStateException(("Navigator " + fm1Var + " is replacing an already attached " + fm1Var2).toString());
        }
        if (!fm1Var.e()) {
            return (fm1) this.a.put(str, fm1Var);
        }
        throw new IllegalStateException(("Navigator " + fm1Var + " is already attached to another NavController").toString());
    }

    public fm1 d(String str) {
        v11.e(str, "name");
        if (!b.b(str)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        fm1 fm1Var = (fm1) this.a.get(str);
        if (fm1Var != null) {
            return fm1Var;
        }
        throw new IllegalStateException("Could not find Navigator with name \"" + str + "\". You must call NavController.addNavigator() for each navigation type.");
    }

    public final Map e() {
        return dc1.o(this.a);
    }
}
