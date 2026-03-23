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
import defpackage.fm1;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@fm1.b("dialog")
/* loaded from: classes.dex */
public final class id0 extends fm1 {
    private static final a i = new a(null);
    private final Context d;
    private final FragmentManager e;
    private final Set f;
    private final c g;
    private final Map h;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class b extends sk1 implements tn0 {
        private String t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(fm1 fm1Var) {
            super(fm1Var);
            v11.e(fm1Var, "fragmentNavigator");
        }

        @Override // defpackage.sk1
        public void B(Context context, AttributeSet attributeSet) {
            v11.e(context, "context");
            v11.e(attributeSet, "attrs");
            super.B(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, e22.a);
            v11.d(obtainAttributes, "obtainAttributes(...)");
            String string = obtainAttributes.getString(e22.b);
            if (string != null) {
                J(string);
            }
            obtainAttributes.recycle();
        }

        public final String I() {
            String str = this.t;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            v11.c(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        public final b J(String str) {
            v11.e(str, "className");
            this.t = str;
            return this;
        }

        @Override // defpackage.sk1
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof b) && super.equals(obj) && v11.a(this.t, ((b) obj).t);
        }

        @Override // defpackage.sk1
        public int hashCode() {
            int hashCode = super.hashCode() * 31;
            String str = this.t;
            return hashCode + (str != null ? str.hashCode() : 0);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements l {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        public void b(p61 p61Var, i.a aVar) {
            int i;
            v11.e(p61Var, "source");
            v11.e(aVar, "event");
            int i2 = a.a[aVar.ordinal()];
            if (i2 == 1) {
                f fVar = (f) p61Var;
                Iterable iterable = (Iterable) id0.this.d().c().getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (v11.a(((ui1) it.next()).g(), fVar.q0())) {
                            return;
                        }
                    }
                }
                fVar.n2();
                return;
            }
            Object obj = null;
            if (i2 == 2) {
                f fVar2 = (f) p61Var;
                for (Object obj2 : (Iterable) id0.this.d().d().getValue()) {
                    if (v11.a(((ui1) obj2).g(), fVar2.q0())) {
                        obj = obj2;
                    }
                }
                ui1 ui1Var = (ui1) obj;
                if (ui1Var != null) {
                    id0.this.d().f(ui1Var);
                    return;
                }
                return;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    return;
                }
                f fVar3 = (f) p61Var;
                for (Object obj3 : (Iterable) id0.this.d().d().getValue()) {
                    if (v11.a(((ui1) obj3).g(), fVar3.q0())) {
                        obj = obj3;
                    }
                }
                ui1 ui1Var2 = (ui1) obj;
                if (ui1Var2 != null) {
                    id0.this.d().f(ui1Var2);
                }
                fVar3.E().d(this);
                return;
            }
            f fVar4 = (f) p61Var;
            if (fVar4.w2().isShowing()) {
                return;
            }
            List list = (List) id0.this.d().c().getValue();
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (v11.a(((ui1) listIterator.previous()).g(), fVar4.q0())) {
                        i = listIterator.nextIndex();
                        break;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            ui1 ui1Var3 = (ui1) j10.R(list, i);
            if (!v11.a(j10.Z(list), ui1Var3)) {
                Log.i("DialogFragmentNavigator", "Dialog " + fVar4 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
            }
            if (ui1Var3 != null) {
                id0.this.w(i, ui1Var3, false);
            }
        }
    }

    public id0(Context context, FragmentManager fragmentManager) {
        v11.e(context, "context");
        v11.e(fragmentManager, "fragmentManager");
        this.d = context;
        this.e = fragmentManager;
        this.f = new LinkedHashSet();
        this.g = new c();
        this.h = new LinkedHashMap();
    }

    private final f t(ui1 ui1Var) {
        sk1 e = ui1Var.e();
        v11.c(e, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        b bVar = (b) e;
        String I = bVar.I();
        if (I.charAt(0) == '.') {
            I = this.d.getPackageName() + I;
        }
        Fragment a2 = this.e.t0().a(this.d.getClassLoader(), I);
        v11.d(a2, "instantiate(...)");
        if (f.class.isAssignableFrom(a2.getClass())) {
            f fVar = (f) a2;
            fVar.X1(ui1Var.c());
            fVar.E().a(this.g);
            this.h.put(ui1Var.g(), fVar);
            return fVar;
        }
        throw new IllegalArgumentException(("Dialog destination " + bVar.I() + " is not an instance of DialogFragment").toString());
    }

    private final void u(ui1 ui1Var) {
        t(ui1Var).B2(this.e, ui1Var.g());
        ui1 ui1Var2 = (ui1) j10.Z((List) d().c().getValue());
        boolean M = j10.M((Iterable) d().d().getValue(), ui1Var2);
        d().m(ui1Var);
        if (ui1Var2 == null || M) {
            return;
        }
        d().f(ui1Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(id0 id0Var, FragmentManager fragmentManager, Fragment fragment) {
        v11.e(fragmentManager, "<unused var>");
        v11.e(fragment, "childFragment");
        Set set = id0Var.f;
        if (qs2.a(set).remove(fragment.q0())) {
            fragment.E().a(id0Var.g);
        }
        Map map = id0Var.h;
        qs2.c(map).remove(fragment.q0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(int i2, ui1 ui1Var, boolean z) {
        ui1 ui1Var2 = (ui1) j10.R((List) d().c().getValue(), i2 - 1);
        boolean M = j10.M((Iterable) d().d().getValue(), ui1Var2);
        d().j(ui1Var, z);
        if (ui1Var2 == null || M) {
            return;
        }
        d().f(ui1Var2);
    }

    @Override // defpackage.fm1
    public void g(List list, jl1 jl1Var, fm1.a aVar) {
        v11.e(list, "entries");
        if (this.e.Q0()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u((ui1) it.next());
        }
    }

    @Override // defpackage.fm1
    public void i(im1 im1Var) {
        i E;
        v11.e(im1Var, "state");
        super.i(im1Var);
        for (ui1 ui1Var : (List) im1Var.c().getValue()) {
            f fVar = (f) this.e.h0(ui1Var.g());
            if (fVar == null || (E = fVar.E()) == null) {
                this.f.add(ui1Var.g());
            } else {
                E.a(this.g);
            }
        }
        this.e.i(new oq0() { // from class: hd0
            @Override // defpackage.oq0
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                id0.v(id0.this, fragmentManager, fragment);
            }
        });
    }

    @Override // defpackage.fm1
    public void j(ui1 ui1Var) {
        v11.e(ui1Var, "backStackEntry");
        if (this.e.Q0()) {
            Log.i("DialogFragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        f fVar = (f) this.h.get(ui1Var.g());
        if (fVar == null) {
            Fragment h0 = this.e.h0(ui1Var.g());
            fVar = h0 instanceof f ? (f) h0 : null;
        }
        if (fVar != null) {
            fVar.E().d(this.g);
            fVar.n2();
        }
        t(ui1Var).B2(this.e, ui1Var.g());
        d().h(ui1Var);
    }

    @Override // defpackage.fm1
    public void n(ui1 ui1Var, boolean z) {
        v11.e(ui1Var, "popUpTo");
        if (this.e.Q0()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) d().c().getValue();
        int indexOf = list.indexOf(ui1Var);
        Iterator it = j10.e0(list.subList(indexOf, list.size())).iterator();
        while (it.hasNext()) {
            Fragment h0 = this.e.h0(((ui1) it.next()).g());
            if (h0 != null) {
                ((f) h0).n2();
            }
        }
        w(indexOf, ui1Var, z);
    }

    @Override // defpackage.fm1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public b c() {
        return new b(this);
    }
}
