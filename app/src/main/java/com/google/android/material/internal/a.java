package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.m;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import defpackage.ab3;
import defpackage.bf3;
import defpackage.c1;
import defpackage.e0;
import defpackage.v03;
import defpackage.y92;
import defpackage.ya2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a implements androidx.appcompat.view.menu.j {
    RippleDrawable A;
    int B;
    int C;
    int D;
    int E;
    int F;
    int G;
    int H;
    int I;
    boolean J;
    private int L;
    private int M;
    int N;
    private NavigationMenuView m;
    LinearLayout n;
    private j.a o;
    androidx.appcompat.view.menu.e p;
    private int q;
    c r;
    LayoutInflater s;
    ColorStateList u;
    ColorStateList x;
    ColorStateList y;
    Drawable z;
    int t = 0;
    int v = 0;
    boolean w = true;
    boolean K = true;
    private int O = -1;
    final View.OnClickListener P = new ViewOnClickListenerC0074a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC0074a implements View.OnClickListener {
        ViewOnClickListenerC0074a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = true;
            a.this.Y(true);
            androidx.appcompat.view.menu.g itemData = ((NavigationMenuItemView) view).getItemData();
            a aVar = a.this;
            boolean P = aVar.p.P(itemData, aVar, 0);
            if (itemData != null && itemData.isCheckable() && P) {
                a.this.r.X(itemData);
            } else {
                z = false;
            }
            a.this.Y(false);
            if (z) {
                a.this.c(false);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class b extends l {
        public b(View view) {
            super(view);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class c extends RecyclerView.h {
        private final ArrayList d = new ArrayList();
        private androidx.appcompat.view.menu.g e;
        private boolean f;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: com.google.android.material.internal.a$c$a, reason: collision with other inner class name */
        class C0075a extends e0 {
            final /* synthetic */ int d;
            final /* synthetic */ boolean e;

            C0075a(int i, boolean z) {
                this.d = i;
                this.e = z;
            }

            @Override // defpackage.e0
            public void g(View view, c1 c1Var) {
                super.g(view, c1Var);
                c1Var.x0(c1.g.a(c.this.M(this.d), 1, 1, 1, this.e, view.isSelected()));
            }
        }

        c() {
            U();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int M(int i) {
            int i2 = i;
            for (int i3 = 0; i3 < i; i3++) {
                if (a.this.r.j(i3) == 2 || a.this.r.j(i3) == 3) {
                    i2--;
                }
            }
            return i2;
        }

        private void N(int i, int i2) {
            while (i < i2) {
                ((g) this.d.get(i)).b = true;
                i++;
            }
        }

        private void U() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.d.clear();
            this.d.add(new d());
            int size = a.this.p.G().size();
            int i = -1;
            boolean z = false;
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) a.this.p.G().get(i3);
                if (gVar.isChecked()) {
                    X(gVar);
                }
                if (gVar.isCheckable()) {
                    gVar.t(false);
                }
                if (gVar.hasSubMenu()) {
                    SubMenu subMenu = gVar.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i3 != 0) {
                            this.d.add(new f(a.this.N, 0));
                        }
                        this.d.add(new g(gVar));
                        int size2 = this.d.size();
                        int size3 = subMenu.size();
                        boolean z2 = false;
                        for (int i4 = 0; i4 < size3; i4++) {
                            androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) subMenu.getItem(i4);
                            if (gVar2.isVisible()) {
                                if (!z2 && gVar2.getIcon() != null) {
                                    z2 = true;
                                }
                                if (gVar2.isCheckable()) {
                                    gVar2.t(false);
                                }
                                if (gVar2.isChecked()) {
                                    X(gVar2);
                                }
                                this.d.add(new g(gVar2));
                            }
                        }
                        if (z2) {
                            N(size2, this.d.size());
                        }
                    }
                } else {
                    int groupId = gVar.getGroupId();
                    if (groupId != i) {
                        i2 = this.d.size();
                        z = gVar.getIcon() != null;
                        if (i3 != 0) {
                            i2++;
                            ArrayList arrayList = this.d;
                            int i5 = a.this.N;
                            arrayList.add(new f(i5, i5));
                        }
                    } else if (!z && gVar.getIcon() != null) {
                        N(i2, this.d.size());
                        z = true;
                    }
                    g gVar3 = new g(gVar);
                    gVar3.b = z;
                    this.d.add(gVar3);
                    i = groupId;
                }
            }
            this.f = false;
        }

        private void W(View view, int i, boolean z) {
            ab3.j0(view, new C0075a(i, z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a0() {
            for (int i = 0; i < this.d.size(); i++) {
                if (this.d.get(i) instanceof f) {
                    o(i);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b0() {
            for (int i = 0; i < this.d.size(); i++) {
                if ((this.d.get(i) instanceof g) && j(i) == 1) {
                    o(i);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c0() {
            for (int i = 0; i < this.d.size(); i++) {
                if ((this.d.get(i) instanceof g) && j(i) == 0) {
                    o(i);
                }
            }
        }

        public Bundle O() {
            Bundle bundle = new Bundle();
            androidx.appcompat.view.menu.g gVar = this.e;
            if (gVar != null) {
                bundle.putInt("android:menu:checked", gVar.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.d.size();
            for (int i = 0; i < size; i++) {
                e eVar = (e) this.d.get(i);
                if (eVar instanceof g) {
                    androidx.appcompat.view.menu.g a = ((g) eVar).a();
                    View actionView = a != null ? a.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(a.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        public androidx.appcompat.view.menu.g P() {
            return this.e;
        }

        int Q() {
            int i = 0;
            for (int i2 = 0; i2 < a.this.r.a(); i2++) {
                int j = a.this.r.j(i2);
                if (j == 0 || j == 1) {
                    i++;
                }
            }
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* renamed from: R, reason: merged with bridge method [inline-methods] */
        public void w(l lVar, int i) {
            int j = j(i);
            if (j != 0) {
                if (j != 1) {
                    if (j != 2) {
                        return;
                    }
                    f fVar = (f) this.d.get(i);
                    lVar.a.setPaddingRelative(a.this.F, fVar.b(), a.this.G, fVar.a());
                    return;
                }
                TextView textView = (TextView) lVar.a;
                textView.setText(((g) this.d.get(i)).a().getTitle());
                v03.o(textView, a.this.t);
                textView.setPaddingRelative(a.this.H, textView.getPaddingTop(), a.this.I, textView.getPaddingBottom());
                ColorStateList colorStateList = a.this.u;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                W(textView, i, true);
                return;
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.a;
            navigationMenuItemView.setIconTintList(a.this.y);
            navigationMenuItemView.setTextAppearance(a.this.v);
            ColorStateList colorStateList2 = a.this.x;
            if (colorStateList2 != null) {
                navigationMenuItemView.setTextColor(colorStateList2);
            }
            Drawable drawable = a.this.z;
            navigationMenuItemView.setBackground(drawable != null ? drawable.getConstantState().newDrawable() : null);
            RippleDrawable rippleDrawable = a.this.A;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            g gVar = (g) this.d.get(i);
            navigationMenuItemView.setNeedsEmptyIcon(gVar.b);
            a aVar = a.this;
            int i2 = aVar.B;
            int i3 = aVar.C;
            navigationMenuItemView.setPadding(i2, i3, i2, i3);
            navigationMenuItemView.setIconPadding(a.this.D);
            a aVar2 = a.this;
            if (aVar2.J) {
                navigationMenuItemView.setIconSize(aVar2.E);
            }
            navigationMenuItemView.setMaxLines(a.this.L);
            navigationMenuItemView.B(gVar.a(), a.this.w);
            W(navigationMenuItemView, i, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* renamed from: S, reason: merged with bridge method [inline-methods] */
        public l y(ViewGroup viewGroup, int i) {
            if (i == 0) {
                a aVar = a.this;
                return new i(aVar.s, viewGroup, aVar.P);
            }
            if (i == 1) {
                return new k(a.this.s, viewGroup);
            }
            if (i == 2) {
                return new j(a.this.s, viewGroup);
            }
            if (i != 3) {
                return null;
            }
            return new b(a.this.n);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* renamed from: T, reason: merged with bridge method [inline-methods] */
        public void D(l lVar) {
            if (lVar instanceof i) {
                ((NavigationMenuItemView) lVar.a).C();
            }
        }

        public void V(Bundle bundle) {
            androidx.appcompat.view.menu.g a;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            androidx.appcompat.view.menu.g a2;
            int i = bundle.getInt("android:menu:checked", 0);
            if (i != 0) {
                this.f = true;
                int size = this.d.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    e eVar = (e) this.d.get(i2);
                    if ((eVar instanceof g) && (a2 = ((g) eVar).a()) != null && a2.getItemId() == i) {
                        X(a2);
                        break;
                    }
                    i2++;
                }
                this.f = false;
                U();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.d.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    e eVar2 = (e) this.d.get(i3);
                    if ((eVar2 instanceof g) && (a = ((g) eVar2).a()) != null && (actionView = a.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(a.getItemId())) != null) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        public void X(androidx.appcompat.view.menu.g gVar) {
            if (this.e == gVar || !gVar.isCheckable()) {
                return;
            }
            androidx.appcompat.view.menu.g gVar2 = this.e;
            if (gVar2 != null) {
                gVar2.setChecked(false);
            }
            this.e = gVar;
            gVar.setChecked(true);
        }

        public void Y(boolean z) {
            this.f = z;
        }

        public void Z() {
            int size = this.d.size();
            U();
            n();
            if (size == this.d.size()) {
                r(0, this.d.size());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int a() {
            return this.d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public long i(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int j(int i) {
            e eVar = (e) this.d.get(i);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class d implements e {
        d() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private interface e {
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class f implements e {
        private final int a;
        private final int b;

        public f(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public int a() {
            return this.b;
        }

        public int b() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class g implements e {
        private final androidx.appcompat.view.menu.g a;
        boolean b;

        g(androidx.appcompat.view.menu.g gVar) {
            this.a = gVar;
        }

        public androidx.appcompat.view.menu.g a() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class h extends p {
        h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.p, defpackage.e0
        public void g(View view, c1 c1Var) {
            super.g(view, c1Var);
            c1Var.w0(c1.f.a(a.this.r.Q(), 1, false));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class i extends l {
        public i(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(ya2.e, viewGroup, false));
            this.a.setOnClickListener(onClickListener);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class j extends l {
        public j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(ya2.g, viewGroup, false));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class k extends l {
        public k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(ya2.h, viewGroup, false));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static abstract class l extends RecyclerView.d0 {
        public l(View view) {
            super(view);
        }
    }

    private boolean B() {
        return q() > 0;
    }

    private void Z() {
        c cVar = this.r;
        if (cVar != null) {
            cVar.a0();
        }
    }

    private void a0() {
        c cVar = this.r;
        if (cVar != null) {
            cVar.b0();
        }
    }

    private void b0() {
        c cVar = this.r;
        if (cVar != null) {
            cVar.c0();
        }
    }

    private void c0() {
        int i2 = (B() || !this.K) ? 0 : this.M;
        NavigationMenuView navigationMenuView = this.m;
        navigationMenuView.setPadding(0, i2, 0, navigationMenuView.getPaddingBottom());
    }

    public int A() {
        return this.H;
    }

    public View C(int i2) {
        View inflate = this.s.inflate(i2, (ViewGroup) this.n, false);
        h(inflate);
        return inflate;
    }

    public void D(boolean z) {
        if (this.K != z) {
            this.K = z;
            c0();
        }
    }

    public void E(androidx.appcompat.view.menu.g gVar) {
        this.r.X(gVar);
    }

    public void F(int i2) {
        this.G = i2;
        Z();
    }

    public void G(int i2) {
        this.F = i2;
        Z();
    }

    public void H(int i2) {
        this.q = i2;
    }

    public void I(Drawable drawable) {
        this.z = drawable;
        b0();
    }

    public void J(RippleDrawable rippleDrawable) {
        this.A = rippleDrawable;
        b0();
    }

    public void K(int i2) {
        this.B = i2;
        b0();
    }

    public void L(int i2) {
        this.D = i2;
        b0();
    }

    public void M(int i2) {
        if (this.E != i2) {
            this.E = i2;
            this.J = true;
            b0();
        }
    }

    public void N(ColorStateList colorStateList) {
        this.y = colorStateList;
        b0();
    }

    public void O(int i2) {
        this.L = i2;
        b0();
    }

    public void P(int i2) {
        this.v = i2;
        b0();
    }

    public void Q(boolean z) {
        this.w = z;
        b0();
    }

    public void R(ColorStateList colorStateList) {
        this.x = colorStateList;
        b0();
    }

    public void S(int i2) {
        this.C = i2;
        b0();
    }

    public void T(int i2) {
        this.O = i2;
        NavigationMenuView navigationMenuView = this.m;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i2);
        }
    }

    public void U(ColorStateList colorStateList) {
        this.u = colorStateList;
        a0();
    }

    public void V(int i2) {
        this.I = i2;
        a0();
    }

    public void W(int i2) {
        this.H = i2;
        a0();
    }

    public void X(int i2) {
        this.t = i2;
        a0();
    }

    public void Y(boolean z) {
        c cVar = this.r;
        if (cVar != null) {
            cVar.Y(z);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(androidx.appcompat.view.menu.e eVar, boolean z) {
        j.a aVar = this.o;
        if (aVar != null) {
            aVar.b(eVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z) {
        c cVar = this.r;
        if (cVar != null) {
            cVar.Z();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public int getId() {
        return this.q;
    }

    public void h(View view) {
        this.n.addView(view);
        NavigationMenuView navigationMenuView = this.m;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(Context context, androidx.appcompat.view.menu.e eVar) {
        this.s = LayoutInflater.from(context);
        this.p = eVar;
        this.N = context.getResources().getDimensionPixelOffset(y92.m);
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.m.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.r.V(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.n.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    public void k(bf3 bf3Var) {
        int m = bf3Var.m();
        if (this.M != m) {
            this.M = m;
            c0();
        }
        NavigationMenuView navigationMenuView = this.m;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, bf3Var.j());
        ab3.g(this.n, bf3Var);
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean l(m mVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable m() {
        Bundle bundle = new Bundle();
        if (this.m != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.m.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.r;
        if (cVar != null) {
            bundle.putBundle("android:menu:adapter", cVar.O());
        }
        if (this.n != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.n.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    public androidx.appcompat.view.menu.g n() {
        return this.r.P();
    }

    public int o() {
        return this.G;
    }

    public int p() {
        return this.F;
    }

    public int q() {
        return this.n.getChildCount();
    }

    public Drawable r() {
        return this.z;
    }

    public int s() {
        return this.B;
    }

    public int t() {
        return this.D;
    }

    public int u() {
        return this.L;
    }

    public ColorStateList v() {
        return this.x;
    }

    public ColorStateList w() {
        return this.y;
    }

    public int x() {
        return this.C;
    }

    public androidx.appcompat.view.menu.k y(ViewGroup viewGroup) {
        if (this.m == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.s.inflate(ya2.i, viewGroup, false);
            this.m = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new h(this.m));
            if (this.r == null) {
                c cVar = new c();
                this.r = cVar;
                cVar.F(true);
            }
            int i2 = this.O;
            if (i2 != -1) {
                this.m.setOverScrollMode(i2);
            }
            LinearLayout linearLayout = (LinearLayout) this.s.inflate(ya2.f, (ViewGroup) this.m, false);
            this.n = linearLayout;
            linearLayout.setImportantForAccessibility(2);
            this.m.setAdapter(this.r);
        }
        return this.m;
    }

    public int z() {
        return this.I;
    }
}
