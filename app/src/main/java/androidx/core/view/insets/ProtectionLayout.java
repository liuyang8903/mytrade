package androidx.core.view.insets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.k72;
import defpackage.pa2;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ProtectionLayout extends FrameLayout {
    private static final Object o = new Object();
    private final List m;
    private a n;

    public ProtectionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Context context, int i, k72 k72Var) {
        throw null;
    }

    private void b() {
        if (this.m.isEmpty()) {
            return;
        }
        this.n = new a(getOrInstallSystemBarStateMonitor(), this.m);
        int childCount = getChildCount();
        int i = this.n.i();
        for (int i2 = 0; i2 < i; i2++) {
            this.n.h(i2);
            a(getContext(), i2 + childCount, null);
        }
    }

    private void c() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        int i = pa2.R;
        Object tag = viewGroup.getTag(i);
        if (tag instanceof d) {
            d dVar = (d) tag;
            if (dVar.k()) {
                return;
            }
            dVar.h();
            viewGroup.setTag(i, null);
        }
    }

    private void d() {
        if (this.n != null) {
            removeViews(getChildCount() - this.n.i(), this.n.i());
            if (this.n.i() > 0) {
                this.n.h(0);
                throw null;
            }
            this.n.g();
            this.n = null;
        }
    }

    private d getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        int i = pa2.R;
        Object tag = viewGroup.getTag(i);
        if (tag instanceof d) {
            return (d) tag;
        }
        d dVar = new d(viewGroup);
        viewGroup.setTag(i, dVar);
        return dVar;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != o) {
            a aVar = this.n;
            int childCount = getChildCount() - (aVar != null ? aVar.i() : 0);
            if (i > childCount || i < 0) {
                i = childCount;
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.n != null) {
            d();
        }
        b();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        c();
    }

    public void setProtections(List<k72> list) {
        this.m.clear();
        this.m.addAll(list);
        if (isAttachedToWindow()) {
            d();
            b();
            requestApplyInsets();
        }
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.m = new ArrayList();
    }
}
