package androidx.core.view.insets;

import android.graphics.RectF;
import androidx.core.view.insets.d;
import defpackage.he3;
import defpackage.k72;
import defpackage.n51;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class a implements d.c {
    private final ArrayList a = new ArrayList();
    private final d b;
    private n51 c;
    private n51 d;
    private int e;
    private boolean f;

    a(d dVar, List list) {
        n51 n51Var = n51.e;
        this.c = n51Var;
        this.d = n51Var;
        f(list, false);
        f(list, true);
        dVar.g(this);
        this.b = dVar;
    }

    private void f(List list, boolean z) {
        if (list.size() <= 0) {
            return;
        }
        he3.a(list.get(0));
        throw null;
    }

    private void j() {
        n51 n51Var = n51.e;
        int size = this.a.size() - 1;
        if (size < 0) {
            return;
        }
        he3.a(this.a.get(size));
        throw null;
    }

    @Override // androidx.core.view.insets.d.c
    public void a() {
        int i = this.e;
        boolean z = i > 0;
        int i2 = i - 1;
        this.e = i2;
        if (z && i2 == 0) {
            j();
        }
    }

    @Override // androidx.core.view.insets.d.c
    public void b(int i, n51 n51Var, RectF rectF) {
        int size = this.a.size() - 1;
        if (size < 0) {
            return;
        }
        he3.a(this.a.get(size));
        throw null;
    }

    @Override // androidx.core.view.insets.d.c
    public void c(n51 n51Var, n51 n51Var2) {
        this.c = n51Var;
        this.d = n51Var2;
        j();
    }

    @Override // androidx.core.view.insets.d.c
    public void d() {
        this.e++;
    }

    @Override // androidx.core.view.insets.d.c
    public void e(int i) {
        int size = this.a.size() - 1;
        if (size < 0) {
            return;
        }
        he3.a(this.a.get(size));
        throw null;
    }

    void g() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.b.l(this);
        int size = this.a.size() - 1;
        if (size < 0) {
            this.a.clear();
        } else {
            he3.a(this.a.get(size));
            throw null;
        }
    }

    k72 h(int i) {
        he3.a(this.a.get(i));
        return null;
    }

    int i() {
        return this.a.size();
    }
}
