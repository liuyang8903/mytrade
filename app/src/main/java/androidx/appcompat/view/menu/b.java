package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.u;
import defpackage.iu0;
import defpackage.q02;
import defpackage.q12;
import defpackage.zd1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class b extends h implements j, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int N = q12.g;
    private View A;
    View B;
    private boolean D;
    private boolean E;
    private int F;
    private int G;
    private boolean I;
    private j.a J;
    ViewTreeObserver K;
    private PopupWindow.OnDismissListener L;
    boolean M;
    private final Context n;
    private final int o;
    private final int p;
    private final int q;
    private final boolean r;
    final Handler s;
    private final List t = new ArrayList();
    final List u = new ArrayList();
    final ViewTreeObserver.OnGlobalLayoutListener v = new a();
    private final View.OnAttachStateChangeListener w = new ViewOnAttachStateChangeListenerC0008b();
    private final zd1 x = new c();
    private int y = 0;
    private int z = 0;
    private boolean H = false;
    private int C = F();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.a() || b.this.u.size() <= 0 || ((d) b.this.u.get(0)).a.B()) {
                return;
            }
            View view = b.this.B;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator it = b.this.u.iterator();
            while (it.hasNext()) {
                ((d) it.next()).a.h();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements zd1 {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a implements Runnable {
            final /* synthetic */ d m;
            final /* synthetic */ MenuItem n;
            final /* synthetic */ e o;

            a(d dVar, MenuItem menuItem, e eVar) {
                this.m = dVar;
                this.n = menuItem;
                this.o = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.m;
                if (dVar != null) {
                    b.this.M = true;
                    dVar.b.e(false);
                    b.this.M = false;
                }
                if (this.n.isEnabled() && this.n.hasSubMenu()) {
                    this.o.O(this.n, 4);
                }
            }
        }

        c() {
        }

        @Override // defpackage.zd1
        public void d(e eVar, MenuItem menuItem) {
            b.this.s.removeCallbacksAndMessages(null);
            int size = b.this.u.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (eVar == ((d) b.this.u.get(i)).b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            b.this.s.postAtTime(new a(i2 < b.this.u.size() ? (d) b.this.u.get(i2) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // defpackage.zd1
        public void g(e eVar, MenuItem menuItem) {
            b.this.s.removeCallbacksAndMessages(eVar);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class d {
        public final u a;
        public final e b;
        public final int c;

        public d(u uVar, e eVar, int i) {
            this.a = uVar;
            this.b = eVar;
            this.c = i;
        }

        public ListView a() {
            return this.a.k();
        }
    }

    public b(Context context, View view, int i, int i2, boolean z) {
        this.n = context;
        this.A = view;
        this.p = i;
        this.q = i2;
        this.r = z;
        Resources resources = context.getResources();
        this.o = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(q02.b));
        this.s = new Handler();
    }

    private u B() {
        u uVar = new u(this.n, null, this.p, this.q);
        uVar.U(this.x);
        uVar.L(this);
        uVar.K(this);
        uVar.D(this.A);
        uVar.G(this.z);
        uVar.J(true);
        uVar.I(2);
        return uVar;
    }

    private int C(e eVar) {
        int size = this.u.size();
        for (int i = 0; i < size; i++) {
            if (eVar == ((d) this.u.get(i)).b) {
                return i;
            }
        }
        return -1;
    }

    private MenuItem D(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = eVar.getItem(i);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View E(d dVar, e eVar) {
        androidx.appcompat.view.menu.d dVar2;
        int i;
        int firstVisiblePosition;
        MenuItem D = D(dVar.b, eVar);
        if (D == null) {
            return null;
        }
        ListView a2 = dVar.a();
        ListAdapter adapter = a2.getAdapter();
        int i2 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i = headerViewListAdapter.getHeadersCount();
            dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (androidx.appcompat.view.menu.d) adapter;
            i = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i2 >= count) {
                i2 = -1;
                break;
            }
            if (D == dVar2.getItem(i2)) {
                break;
            }
            i2++;
        }
        if (i2 != -1 && (firstVisiblePosition = (i2 + i) - a2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a2.getChildCount()) {
            return a2.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int F() {
        return this.A.getLayoutDirection() == 1 ? 0 : 1;
    }

    private int G(int i) {
        List list = this.u;
        ListView a2 = ((d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        a2.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.B.getWindowVisibleDisplayFrame(rect);
        return this.C == 1 ? (iArr[0] + a2.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }

    private void H(e eVar) {
        d dVar;
        View view;
        int i;
        int i2;
        int i3;
        LayoutInflater from = LayoutInflater.from(this.n);
        androidx.appcompat.view.menu.d dVar2 = new androidx.appcompat.view.menu.d(eVar, from, this.r, N);
        if (!a() && this.H) {
            dVar2.f(true);
        } else if (a()) {
            dVar2.f(h.z(eVar));
        }
        int q = h.q(dVar2, null, this.n, this.o);
        u B = B();
        B.p(dVar2);
        B.F(q);
        B.G(this.z);
        if (this.u.size() > 0) {
            List list = this.u;
            dVar = (d) list.get(list.size() - 1);
            view = E(dVar, eVar);
        } else {
            dVar = null;
            view = null;
        }
        if (view != null) {
            B.V(false);
            B.S(null);
            int G = G(q);
            boolean z = G == 1;
            this.C = G;
            if (Build.VERSION.SDK_INT >= 26) {
                B.D(view);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.A.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.z & 7) == 5) {
                    iArr[0] = iArr[0] + this.A.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.z & 5) == 5) {
                if (!z) {
                    q = view.getWidth();
                    i3 = i - q;
                }
                i3 = i + q;
            } else {
                if (z) {
                    q = view.getWidth();
                    i3 = i + q;
                }
                i3 = i - q;
            }
            B.e(i3);
            B.N(true);
            B.l(i2);
        } else {
            if (this.D) {
                B.e(this.F);
            }
            if (this.E) {
                B.l(this.G);
            }
            B.H(p());
        }
        this.u.add(new d(B, eVar, this.C));
        B.h();
        ListView k = B.k();
        k.setOnKeyListener(this);
        if (dVar == null && this.I && eVar.z() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(q12.n, (ViewGroup) k, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.z());
            k.addHeaderView(frameLayout, null, false);
            B.h();
        }
    }

    @Override // defpackage.jf2
    public boolean a() {
        return this.u.size() > 0 && ((d) this.u.get(0)).a.a();
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z) {
        int C = C(eVar);
        if (C < 0) {
            return;
        }
        int i = C + 1;
        if (i < this.u.size()) {
            ((d) this.u.get(i)).b.e(false);
        }
        d dVar = (d) this.u.remove(C);
        dVar.b.R(this);
        if (this.M) {
            dVar.a.T(null);
            dVar.a.E(0);
        }
        dVar.a.dismiss();
        int size = this.u.size();
        if (size > 0) {
            this.C = ((d) this.u.get(size - 1)).c;
        } else {
            this.C = F();
        }
        if (size != 0) {
            if (z) {
                ((d) this.u.get(0)).b.e(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.J;
        if (aVar != null) {
            aVar.b(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.K;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.K.removeGlobalOnLayoutListener(this.v);
            }
            this.K = null;
        }
        this.B.removeOnAttachStateChangeListener(this.w);
        this.L.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z) {
        Iterator it = this.u.iterator();
        while (it.hasNext()) {
            h.A(((d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d() {
        return false;
    }

    @Override // defpackage.jf2
    public void dismiss() {
        int size = this.u.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.u.toArray(new d[size]);
            for (int i = size - 1; i >= 0; i--) {
                d dVar = dVarArr[i];
                if (dVar.a.a()) {
                    dVar.a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(j.a aVar) {
        this.J = aVar;
    }

    @Override // defpackage.jf2
    public void h() {
        if (a()) {
            return;
        }
        Iterator it = this.t.iterator();
        while (it.hasNext()) {
            H((e) it.next());
        }
        this.t.clear();
        View view = this.A;
        this.B = view;
        if (view != null) {
            boolean z = this.K == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.K = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.v);
            }
            this.B.addOnAttachStateChangeListener(this.w);
        }
    }

    @Override // defpackage.jf2
    public ListView k() {
        if (this.u.isEmpty()) {
            return null;
        }
        return ((d) this.u.get(r0.size() - 1)).a();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean l(m mVar) {
        for (d dVar : this.u) {
            if (mVar == dVar.b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        n(mVar);
        j.a aVar = this.J;
        if (aVar != null) {
            aVar.c(mVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable m() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.h
    public void n(e eVar) {
        eVar.c(this, this.n);
        if (a()) {
            H(eVar);
        } else {
            this.t.add(eVar);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    protected boolean o() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.u.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                dVar = null;
                break;
            }
            dVar = (d) this.u.get(i);
            if (!dVar.a.a()) {
                break;
            } else {
                i++;
            }
        }
        if (dVar != null) {
            dVar.b.e(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(View view) {
        if (this.A != view) {
            this.A = view;
            this.z = iu0.b(this.y, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(boolean z) {
        this.H = z;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(int i) {
        if (this.y != i) {
            this.y = i;
            this.z = iu0.b(i, this.A.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(int i) {
        this.D = true;
        this.F = i;
    }

    @Override // androidx.appcompat.view.menu.h
    public void w(PopupWindow.OnDismissListener onDismissListener) {
        this.L = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void x(boolean z) {
        this.I = z;
    }

    @Override // androidx.appcompat.view.menu.h
    public void y(int i) {
        this.E = true;
        this.G = i;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    class ViewOnAttachStateChangeListenerC0008b implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC0008b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.K;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.K = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.K.removeGlobalOnLayoutListener(bVar.v);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(Parcelable parcelable) {
    }
}
