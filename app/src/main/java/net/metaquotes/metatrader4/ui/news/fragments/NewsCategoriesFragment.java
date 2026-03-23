package net.metaquotes.metatrader4.ui.news.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.sy1;
import defpackage.vn1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.news.fragments.NewsCategoriesFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class NewsCategoriesFragment extends a implements View.OnClickListener {
    private vn1 J0;
    private final sy1 K0;

    public NewsCategoriesFragment() {
        super(2);
        this.J0 = null;
        this.K0 = new sy1() { // from class: rn1
            @Override // defpackage.sy1
            public final void a(int i, int i2, Object obj) {
                NewsCategoriesFragment.this.K2(i, i2, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2() {
        this.J0.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K2(int i, int i2, Object obj) {
        FragmentActivity H = H();
        if (H != null) {
            H.runOnUiThread(new Runnable() { // from class: sn1
                @Override // java.lang.Runnable
                public final void run() {
                    NewsCategoriesFragment.this.J2();
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        vn1 vn1Var = new vn1(H());
        this.J0 = vn1Var;
        ViewGroup viewGroup2 = (ViewGroup) vn1Var.findViewById(R.id.layout_favorites);
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(this);
        }
        ViewGroup viewGroup3 = (ViewGroup) this.J0.findViewById(R.id.layout_categories);
        if (viewGroup3 != null) {
            viewGroup3.setOnClickListener(this);
        }
        return this.J0;
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        C2();
        A2(o0(R.string.categories));
        this.J0.c();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.e((short) 5000, this.K0);
            this.J0.b(r0.newsNeedFavorites());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.newsSetCategories(this.J0.getCategories());
            r0.f((short) 5000, this.K0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z;
        if (view == null) {
            return;
        }
        int id = view.getId();
        if (id == R.id.layout_categories) {
            z = false;
        } else if (id != R.id.layout_favorites) {
            return;
        } else {
            z = true;
        }
        this.J0.b(z);
        NavHostFragment.o2(this).P();
    }
}
