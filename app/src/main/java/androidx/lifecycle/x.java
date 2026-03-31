package androidx.lifecycle;

import android.os.Bundle;
import defpackage.bj2;
import defpackage.fj2;
import defpackage.ho1;
import defpackage.k61;
import defpackage.qc0;
import defpackage.vi2;
import defpackage.wi2;
import defpackage.xi2;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class x {
    public static final a c = new a(null);
    private final Map a;
    private vi2 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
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
            k61.b(classLoader);
            bundle.setClassLoader(classLoader);
            return new x(bj2.y(bj2.a(bundle)));
        }

        public final boolean b(Object obj) {
            return wi2.a(obj);
        }

        private a() {
        }
    }

    public x(Map map) {
        k61.e(map, "initialState");
        this.a = new LinkedHashMap();
        this.b = new vi2(map);
    }

    private final ho1 d(String str, boolean z, Object obj) {
        String b2;
        b bVar;
        if (this.b.c().containsKey(str)) {
            b2 = xi2.b(str);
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
        k61.e(str, "key");
        return this.b.b(str);
    }

    public final ho1 c(String str) {
        k61.e(str, "key");
        ho1 d = d(str, false, null);
        k61.c(d, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of androidx.lifecycle.SavedStateHandle.getLiveData>");
        return d;
    }

    public final fj2.b e() {
        return this.b.e();
    }

    public final void f(String str, Object obj) {
        k61.e(str, "key");
        if (c.b(obj)) {
            Object obj2 = this.a.get(str);
            ho1 ho1Var = obj2 instanceof ho1 ? (ho1) obj2 : null;
            if (ho1Var != null) {
                ho1Var.q(obj);
            }
            this.b.h(str, obj);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't put value with type ");
        k61.b(obj);
        sb.append(obj.getClass());
        sb.append(" into saved state");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends ho1 {
        private String l;
        private x m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(x xVar, String str, Object obj) {
            super(obj);
            k61.e(str, "key");
            this.l = str;
            this.m = xVar;
        }

        @Override // defpackage.ho1, androidx.lifecycle.q
        public void q(Object obj) {
            vi2 vi2Var;
            x xVar = this.m;
            if (xVar != null && (vi2Var = xVar.b) != null) {
                vi2Var.h(this.l, obj);
            }
            super.q(obj);
        }

        public b(x xVar, String str) {
            k61.e(str, "key");
            this.l = str;
            this.m = xVar;
        }
    }

    public x() {
        this.a = new LinkedHashMap();
        this.b = new vi2(null, 1, 0 == true ? 1 : 0);
    }
}
