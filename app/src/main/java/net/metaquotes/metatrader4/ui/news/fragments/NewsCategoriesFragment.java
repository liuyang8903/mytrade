package net.metaquotes.metatrader4.ui.news.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.d82;
import defpackage.ku1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.news.fragments.NewsCategoriesFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class NewsCategoriesFragment extends a implements View.OnClickListener {
    private ku1 J0;
    private final d82 K0;

    public NewsCategoriesFragment() {
        super(2);
        this.J0 = null;
        this.K0 = new d82() { // from class: gu1
            @Override // defpackage.d82
            public final void a(int i, int i2, Object obj) {
                NewsCategoriesFragment.this.L2(i, i2, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K2() {
        this.J0.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L2(int i, int i2, Object obj) {
        FragmentActivity H = H();
        if (H != null) {
            H.runOnUiThread(new Runnable() { // from class: hu1
                @Override // java.lang.Runnable
                public final void run() {
                    NewsCategoriesFragment.this.K2();
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ku1 ku1Var = new ku1(H());
        this.J0 = ku1Var;
        ViewGroup viewGroup2 = (ViewGroup) ku1Var.findViewById(R.id.layout_favorites);
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(this);
        }
        ViewGroup viewGroup3 = (ViewGroup) this.J0.findViewById(R.id.layout_categories);
        if (viewGroup3 != null) {
            viewGroup3.setOnClickListener(this);
        }
        return this.J0;
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        D2();
        B2(o0(R.string.categories));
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
