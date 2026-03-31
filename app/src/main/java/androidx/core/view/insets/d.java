package androidx.core.view.insets;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.ab3;
import defpackage.bf3;
import defpackage.by1;
import defpackage.n51;
import defpackage.ne3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class d {
    private final View a;
    private final ArrayList b = new ArrayList();
    private n51 c;
    private n51 d;
    private int e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends View {
        final /* synthetic */ ViewGroup m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, ViewGroup viewGroup) {
            super(context);
            this.m = viewGroup;
        }

        @Override // android.view.View
        protected void onConfigurationChanged(Configuration configuration) {
            Drawable background = this.m.getBackground();
            int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
            if (d.this.e != color) {
                d.this.e = color;
                for (int size = d.this.b.size() - 1; size >= 0; size--) {
                    ((c) d.this.b.get(size)).e(color);
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends ne3.b {
        private final HashMap c;

        b(int i) {
            super(i);
            this.c = new HashMap();
        }

        private boolean f(ne3 ne3Var) {
            return (ne3Var.d() & bf3.p.e()) != 0;
        }

        @Override // ne3.b
        public void b(ne3 ne3Var) {
            if (f(ne3Var)) {
                this.c.remove(ne3Var);
                for (int size = d.this.b.size() - 1; size >= 0; size--) {
                    ((c) d.this.b.get(size)).a();
                }
            }
        }

        @Override // ne3.b
        public void c(ne3 ne3Var) {
            if (f(ne3Var)) {
                for (int size = d.this.b.size() - 1; size >= 0; size--) {
                    ((c) d.this.b.get(size)).d();
                }
            }
        }

        @Override // ne3.b
        public bf3 d(bf3 bf3Var, List list) {
            RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
            int i = 0;
            for (int size = list.size() - 1; size >= 0; size--) {
                ne3 ne3Var = (ne3) list.get(size);
                Integer num = (Integer) this.c.get(ne3Var);
                if (num != null) {
                    int intValue = num.intValue();
                    float a = ne3Var.a();
                    if ((intValue & 1) != 0) {
                        rectF.left = a;
                    }
                    if ((intValue & 2) != 0) {
                        rectF.top = a;
                    }
                    if ((intValue & 4) != 0) {
                        rectF.right = a;
                    }
                    if ((intValue & 8) != 0) {
                        rectF.bottom = a;
                    }
                    i |= intValue;
                }
            }
            n51 i2 = d.this.i(bf3Var);
            for (int size2 = d.this.b.size() - 1; size2 >= 0; size2--) {
                ((c) d.this.b.get(size2)).b(i, i2, rectF);
            }
            return bf3Var;
        }

        @Override // ne3.b
        public ne3.a e(ne3 ne3Var, ne3.a aVar) {
            if (!f(ne3Var)) {
                return aVar;
            }
            n51 b = aVar.b();
            n51 a = aVar.a();
            int i = b.a != a.a ? 1 : 0;
            if (b.b != a.b) {
                i |= 2;
            }
            if (b.c != a.c) {
                i |= 4;
            }
            if (b.d != a.d) {
                i |= 8;
            }
            this.c.put(ne3Var, Integer.valueOf(i));
            return aVar;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface c {
        void a();

        void b(int i, n51 n51Var, RectF rectF);

        void c(n51 n51Var, n51 n51Var2);

        void d();

        void e(int i);
    }

    d(ViewGroup viewGroup) {
        n51 n51Var = n51.e;
        this.c = n51Var;
        this.d = n51Var;
        Drawable background = viewGroup.getBackground();
        this.e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        a aVar = new a(viewGroup.getContext(), viewGroup);
        this.a = aVar;
        aVar.setWillNotDraw(true);
        ab3.t0(aVar, new by1() { // from class: androidx.core.view.insets.b
            @Override // defpackage.by1
            public final bf3 a(View view, bf3 bf3Var) {
                return d.b(d.this, view, bf3Var);
            }
        });
        ab3.A0(aVar, new b(0));
        viewGroup.addView(aVar, 0);
    }

    public static /* synthetic */ void a(d dVar) {
        ViewParent parent = dVar.a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(dVar.a);
        }
    }

    public static /* synthetic */ bf3 b(d dVar, View view, bf3 bf3Var) {
        n51 i = dVar.i(bf3Var);
        n51 j = dVar.j(bf3Var);
        if (!i.equals(dVar.c) || !j.equals(dVar.d)) {
            dVar.c = i;
            dVar.d = j;
            for (int size = dVar.b.size() - 1; size >= 0; size--) {
                ((c) dVar.b.get(size)).c(i, j);
            }
        }
        return bf3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public n51 i(bf3 bf3Var) {
        return n51.b(bf3Var.f(bf3.p.e()), bf3Var.f(bf3.p.f()));
    }

    private n51 j(bf3 bf3Var) {
        return n51.b(bf3Var.g(bf3.p.e()), bf3Var.g(bf3.p.f()));
    }

    void g(c cVar) {
        if (this.b.contains(cVar)) {
            return;
        }
        this.b.add(cVar);
        cVar.c(this.c, this.d);
        cVar.e(this.e);
    }

    void h() {
        this.a.post(new Runnable() { // from class: androidx.core.view.insets.c
            @Override // java.lang.Runnable
            public final void run() {
                d.a(d.this);
            }
        });
    }

    boolean k() {
        return !this.b.isEmpty();
    }

    void l(c cVar) {
        this.b.remove(cVar);
    }
}
