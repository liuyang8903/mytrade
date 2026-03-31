package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import defpackage.rs1;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@rs1.b("dialog")
/* loaded from: classes.dex */
public final class kf0 extends rs1 {
    private static final a i = new a(null);
    private final Context d;
    private final FragmentManager e;
    private final Set f;
    private final c g;
    private final Map h;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class b extends ar1 implements lr0 {
        private String t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(rs1 rs1Var) {
            super(rs1Var);
            k61.e(rs1Var, "fragmentNavigator");
        }

        @Override // defpackage.ar1
        public void C(Context context, AttributeSet attributeSet) {
            k61.e(context, "context");
            k61.e(attributeSet, "attrs");
            super.C(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, ob2.a);
            k61.d(obtainAttributes, "obtainAttributes(...)");
            String string = obtainAttributes.getString(ob2.b);
            if (string != null) {
                L(string);
            }
            obtainAttributes.recycle();
        }

        public final String K() {
            String str = this.t;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            k61.c(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        public final b L(String str) {
            k61.e(str, "className");
            this.t = str;
            return this;
        }

        @Override // defpackage.ar1
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof b) && super.equals(obj) && k61.a(this.t, ((b) obj).t);
        }

        @Override // defpackage.ar1
        public int hashCode() {
            int hashCode = super.hashCode() * 31;
            String str = this.t;
            return hashCode + (str != null ? str.hashCode() : 0);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements l {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[i.a.values().length];
                try {
                    iArr[i.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[i.a.ON_RESUME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[i.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[i.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                a = iArr;
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.l
        public void b(ob1 ob1Var, i.a aVar) {
            int i;
            k61.e(ob1Var, "source");
            k61.e(aVar, "event");
            int i2 = a.a[aVar.ordinal()];
            if (i2 == 1) {
                f fVar = (f) ob1Var;
                Iterable iterable = (Iterable) kf0.this.d().c().getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (k61.a(((cp1) it.next()).g(), fVar.q0())) {
                            return;
                        }
                    }
                }
                fVar.n2();
                return;
            }
            Object obj = null;
            if (i2 == 2) {
                f fVar2 = (f) ob1Var;
                for (Object obj2 : (Iterable) kf0.this.d().d().getValue()) {
                    if (k61.a(((cp1) obj2).g(), fVar2.q0())) {
                        obj = obj2;
                    }
                }
                cp1 cp1Var = (cp1) obj;
                if (cp1Var != null) {
                    kf0.this.d().f(cp1Var);
                    return;
                }
                return;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    return;
                }
                f fVar3 = (f) ob1Var;
                for (Object obj3 : (Iterable) kf0.this.d().d().getValue()) {
                    if (k61.a(((cp1) obj3).g(), fVar3.q0())) {
                        obj = obj3;
                    }
                }
                cp1 cp1Var2 = (cp1) obj;
                if (cp1Var2 != null) {
                    kf0.this.d().f(cp1Var2);
                }
                fVar3.G().d(this);
                return;
            }
            f fVar4 = (f) ob1Var;
            if (fVar4.w2().isShowing()) {
                return;
            }
            List list = (List) kf0.this.d().c().getValue();
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (k61.a(((cp1) listIterator.previous()).g(), fVar4.q0())) {
                        i = listIterator.nextIndex();
                        break;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            cp1 cp1Var3 = (cp1) j20.W(list, i);
            if (!k61.a(j20.f0(list), cp1Var3)) {
                Log.i("DialogFragmentNavigator", "Dialog " + fVar4 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
            }
            if (cp1Var3 != null) {
                kf0.this.w(i, cp1Var3, false);
            }
        }
    }

    public kf0(Context context, FragmentManager fragmentManager) {
        k61.e(context, "context");
        k61.e(fragmentManager, "fragmentManager");
        this.d = context;
        this.e = fragmentManager;
        this.f = new LinkedHashSet();
        this.g = new c();
        this.h = new LinkedHashMap();
    }

    private final f t(cp1 cp1Var) {
        ar1 e = cp1Var.e();
        k61.c(e, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        b bVar = (b) e;
        String K = bVar.K();
        if (K.charAt(0) == '.') {
            K = this.d.getPackageName() + K;
        }
        Fragment a2 = this.e.t0().a(this.d.getClassLoader(), K);
        k61.d(a2, "instantiate(...)");
        if (f.class.isAssignableFrom(a2.getClass())) {
            f fVar = (f) a2;
            fVar.X1(cp1Var.c());
            fVar.G().a(this.g);
            this.h.put(cp1Var.g(), fVar);
            return fVar;
        }
        throw new IllegalArgumentException(("Dialog destination " + bVar.K() + " is not an instance of DialogFragment").toString());
    }

    private final void u(cp1 cp1Var) {
        t(cp1Var).A2(this.e, cp1Var.g());
        cp1 cp1Var2 = (cp1) j20.f0((List) d().c().getValue());
        boolean Q = j20.Q((Iterable) d().d().getValue(), cp1Var2);
        d().m(cp1Var);
        if (cp1Var2 == null || Q) {
            return;
        }
        d().f(cp1Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(kf0 kf0Var, FragmentManager fragmentManager, Fragment fragment) {
        k61.e(fragmentManager, "<unused var>");
        k61.e(fragment, "childFragment");
        Set set = kf0Var.f;
        if (j53.a(set).remove(fragment.q0())) {
            fragment.G().a(kf0Var.g);
        }
        Map map = kf0Var.h;
        j53.c(map).remove(fragment.q0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(int i2, cp1 cp1Var, boolean z) {
        cp1 cp1Var2 = (cp1) j20.W((List) d().c().getValue(), i2 - 1);
        boolean Q = j20.Q((Iterable) d().d().getValue(), cp1Var2);
        d().j(cp1Var, z);
        if (cp1Var2 == null || Q) {
            return;
        }
        d().f(cp1Var2);
    }

    @Override // defpackage.rs1
    public void g(List list, rr1 rr1Var, rs1.a aVar) {
        k61.e(list, "entries");
        if (this.e.Q0()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u((cp1) it.next());
        }
    }

    @Override // defpackage.rs1
    public void i(us1 us1Var) {
        i G;
        k61.e(us1Var, "state");
        super.i(us1Var);
        for (cp1 cp1Var : (List) us1Var.c().getValue()) {
            f fVar = (f) this.e.h0(cp1Var.g());
            if (fVar == null || (G = fVar.G()) == null) {
                this.f.add(cp1Var.g());
            } else {
                G.a(this.g);
            }
        }
        this.e.i(new mu0() { // from class: jf0
            @Override // defpackage.mu0
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                kf0.v(kf0.this, fragmentManager, fragment);
            }
        });
    }

    @Override // defpackage.rs1
    public void j(cp1 cp1Var) {
        k61.e(cp1Var, "backStackEntry");
        if (this.e.Q0()) {
            Log.i("DialogFragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        f fVar = (f) this.h.get(cp1Var.g());
        if (fVar == null) {
            Fragment h0 = this.e.h0(cp1Var.g());
            fVar = h0 instanceof f ? (f) h0 : null;
        }
        if (fVar != null) {
            fVar.G().d(this.g);
            fVar.n2();
        }
        t(cp1Var).A2(this.e, cp1Var.g());
        d().h(cp1Var);
    }

    @Override // defpackage.rs1
    public void n(cp1 cp1Var, boolean z) {
        k61.e(cp1Var, "popUpTo");
        if (this.e.Q0()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) d().c().getValue();
        int indexOf = list.indexOf(cp1Var);
        Iterator it = j20.k0(list.subList(indexOf, list.size())).iterator();
        while (it.hasNext()) {
            Fragment h0 = this.e.h0(((cp1) it.next()).g());
            if (h0 != null) {
                ((f) h0).n2();
            }
        }
        w(indexOf, cp1Var, z);
    }

    @Override // defpackage.rs1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public b c() {
        return new b(this);
    }
}
