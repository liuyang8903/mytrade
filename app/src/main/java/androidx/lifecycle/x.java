package androidx.lifecycle;

import android.os.Bundle;
import defpackage.f82;
import defpackage.g82;
import defpackage.gi1;
import defpackage.h82;
import defpackage.l82;
import defpackage.p82;
import defpackage.sa0;
import defpackage.v11;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class x {
    public static final a c = new a(null);
    private final Map a;
    private f82 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final x a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
            }
            if (bundle == null) {
                return new x();
            }
            ClassLoader classLoader = x.class.getClassLoader();
            v11.b(classLoader);
            bundle.setClassLoader(classLoader);
            return new x(l82.y(l82.a(bundle)));
        }

        public final boolean b(Object obj) {
            return g82.a(obj);
        }

        private a() {
        }
    }

    public x(Map map) {
        v11.e(map, "initialState");
        this.a = new LinkedHashMap();
        this.b = new f82(map);
    }

    private final gi1 d(String str, boolean z, Object obj) {
        String b2;
        b bVar;
        if (this.b.c().containsKey(str)) {
            b2 = h82.b(str);
            throw new IllegalArgumentException(b2.toString());
        }
        Map map = this.a;
        Object obj2 = map.get(str);
        if (obj2 == null) {
            if (this.b.d().containsKey(str)) {
                bVar = new b(this, str, this.b.d().get(str));
            } else if (z) {
                this.b.d().put(str, obj);
                bVar = new b(this, str, obj);
            } else {
                bVar = new b(this, str);
            }
            obj2 = bVar;
            map.put(str, obj2);
        }
        return (b) obj2;
    }

    public final Object b(String str) {
        v11.e(str, "key");
        return this.b.b(str);
    }

    public final gi1 c(String str) {
        v11.e(str, "key");
        gi1 d = d(str, false, null);
        v11.c(d, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of androidx.lifecycle.SavedStateHandle.getLiveData>");
        return d;
    }

    public final p82.b e() {
        return this.b.e();
    }

    public final void f(String str, Object obj) {
        v11.e(str, "key");
        if (c.b(obj)) {
            Object obj2 = this.a.get(str);
            gi1 gi1Var = obj2 instanceof gi1 ? (gi1) obj2 : null;
            if (gi1Var != null) {
                gi1Var.q(obj);
            }
            this.b.h(str, obj);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't put value with type ");
        v11.b(obj);
        sb.append(obj.getClass());
        sb.append(" into saved state");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b extends gi1 {
        private String l;
        private x m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(x xVar, String str, Object obj) {
            super(obj);
            v11.e(str, "key");
            this.l = str;
            this.m = xVar;
        }

        @Override // defpackage.gi1, androidx.lifecycle.q
        public void q(Object obj) {
            f82 f82Var;
            x xVar = this.m;
            if (xVar != null && (f82Var = xVar.b) != null) {
                f82Var.h(this.l, obj);
            }
            super.q(obj);
        }

        public b(x xVar, String str) {
            v11.e(str, "key");
            this.l = str;
            this.m = xVar;
        }
    }

    public x() {
        this.a = new LinkedHashMap();
        this.b = new f82(null, 1, 0 == true ? 1 : 0);
    }
}
