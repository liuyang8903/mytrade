package defpackage;

import androidx.recyclerview.widget.e;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class fu1 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends e.b {
        final /* synthetic */ eu1 a;
        final /* synthetic */ eu1 b;
        final /* synthetic */ e.f c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        a(eu1 eu1Var, eu1 eu1Var2, e.f fVar, int i, int i2) {
            this.a = eu1Var;
            this.b = eu1Var2;
            this.c = fVar;
            this.d = i;
            this.e = i2;
        }

        @Override // androidx.recyclerview.widget.e.b
        public boolean a(int i, int i2) {
            Object item = this.a.getItem(i);
            Object item2 = this.b.getItem(i2);
            if (item == item2) {
                return true;
            }
            return this.c.a(item, item2);
        }

        @Override // androidx.recyclerview.widget.e.b
        public boolean b(int i, int i2) {
            Object item = this.a.getItem(i);
            Object item2 = this.b.getItem(i2);
            if (item == item2) {
                return true;
            }
            return this.c.b(item, item2);
        }

        @Override // androidx.recyclerview.widget.e.b
        public Object c(int i, int i2) {
            Object item = this.a.getItem(i);
            Object item2 = this.b.getItem(i2);
            return item == item2 ? Boolean.TRUE : this.c.c(item, item2);
        }

        @Override // androidx.recyclerview.widget.e.b
        public int d() {
            return this.e;
        }

        @Override // androidx.recyclerview.widget.e.b
        public int e() {
            return this.d;
        }
    }

    public static final du1 a(eu1 eu1Var, eu1 eu1Var2, e.f fVar) {
        v11.e(eu1Var, "<this>");
        v11.e(eu1Var2, "newList");
        v11.e(fVar, "diffCallback");
        a aVar = new a(eu1Var, eu1Var2, fVar, eu1Var.a(), eu1Var2.a());
        boolean z = true;
        e.C0036e c = e.c(aVar, true);
        v11.d(c, "PlaceholderPaddedList<T>…    },\n        true\n    )");
        Iterable i = z22.i(0, eu1Var.a());
        if (!(i instanceof Collection) || !((Collection) i).isEmpty()) {
            Iterator it = i.iterator();
            while (it.hasNext()) {
                if (c.b(((o11) it).nextInt()) != -1) {
                    break;
                }
            }
        }
        z = false;
        return new du1(c, z);
    }

    public static final void b(eu1 eu1Var, f71 f71Var, eu1 eu1Var2, du1 du1Var) {
        v11.e(eu1Var, "<this>");
        v11.e(f71Var, "callback");
        v11.e(eu1Var2, "newList");
        v11.e(du1Var, "diffResult");
        if (du1Var.b()) {
            ks1.a.a(eu1Var, eu1Var2, f71Var, du1Var);
        } else {
            ne0.a.b(f71Var, eu1Var, eu1Var2);
        }
    }

    public static final int c(eu1 eu1Var, du1 du1Var, eu1 eu1Var2, int i) {
        int b;
        v11.e(eu1Var, "<this>");
        v11.e(du1Var, "diffResult");
        v11.e(eu1Var2, "newList");
        if (!du1Var.b()) {
            return z22.f(i, z22.i(0, eu1Var2.d()));
        }
        int b2 = i - eu1Var.b();
        int a2 = eu1Var.a();
        if (b2 >= 0 && b2 < a2) {
            for (int i2 = 0; i2 < 30; i2++) {
                int i3 = ((i2 / 2) * (i2 % 2 == 1 ? -1 : 1)) + b2;
                if (i3 >= 0 && i3 < eu1Var.a() && (b = du1Var.a().b(i3)) != -1) {
                    return b + eu1Var2.b();
                }
            }
        }
        return z22.f(i, z22.i(0, eu1Var2.d()));
    }
}
