package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.s22;
import defpackage.tq0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class k implements LayoutInflater.Factory2 {
    final FragmentManager m;

    k(FragmentManager fragmentManager) {
        this.m = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        o u;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.m);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s22.a);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(s22.b);
        }
        int resourceId = obtainStyledAttributes.getResourceId(s22.c, -1);
        String string = obtainStyledAttributes.getString(s22.d);
        obtainStyledAttributes.recycle();
        if (attributeValue == null || !i.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment g0 = resourceId != -1 ? this.m.g0(resourceId) : null;
        if (g0 == null && string != null) {
            g0 = this.m.h0(string);
        }
        if (g0 == null && id != -1) {
            g0 = this.m.g0(id);
        }
        if (g0 == null) {
            g0 = this.m.t0().a(context.getClassLoader(), attributeValue);
            g0.A = true;
            g0.J = resourceId != 0 ? resourceId : id;
            g0.K = id;
            g0.L = string;
            g0.B = true;
            FragmentManager fragmentManager = this.m;
            g0.F = fragmentManager;
            g0.G = fragmentManager.w0();
            g0.a1(this.m.w0().h(), attributeSet, g0.n);
            u = this.m.h(g0);
            if (FragmentManager.J0(2)) {
                Log.v("FragmentManager", "Fragment " + g0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (g0.B) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            g0.B = true;
            FragmentManager fragmentManager2 = this.m;
            g0.F = fragmentManager2;
            g0.G = fragmentManager2.w0();
            g0.a1(this.m.w0().h(), attributeSet, g0.n);
            u = this.m.u(g0);
            if (FragmentManager.J0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + g0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        tq0.g(g0, viewGroup);
        g0.T = viewGroup;
        u.m();
        u.j();
        View view2 = g0.U;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (g0.U.getTag() == null) {
            g0.U.setTag(string);
        }
        g0.U.addOnAttachStateChangeListener(new a(u));
        return g0.U;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ o m;

        a(o oVar) {
            this.m = oVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment k = this.m.k();
            this.m.m();
            y.r((ViewGroup) k.U.getParent(), k.this.m).n();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
