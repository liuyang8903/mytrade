package net.metaquotes.channels;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.aa1;
import defpackage.hb2;
import defpackage.ja1;
import defpackage.ma2;
import defpackage.py1;
import defpackage.qp1;
import defpackage.qy1;
import defpackage.y91;
import defpackage.za2;
import defpackage.zx1;
import java.util.List;
import net.metaquotes.channels.LanguageListFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class LanguageListFragment extends x1 {
    private RecyclerView T0;
    private final aa1 U0 = new aa1();
    private ja1 V0;
    private String W0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements qy1 {
        a() {
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(y91 y91Var) {
            LanguageListFragment.this.V0.k(y91Var);
            qp1 o2 = NavHostFragment.o2(LanguageListFragment.this);
            Bundle L = LanguageListFragment.this.L();
            if (L != null) {
                o2.s(L.getInt("BACK_STACK_ENTRY")).m().f("language", y91Var);
            }
            o2.P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R2(y91 y91Var) {
        this.U0.b0(y91Var);
        RecyclerView recyclerView = this.T0;
        if (recyclerView != null) {
            recyclerView.m1(this.U0.W());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S2(List list) {
        this.U0.S(list);
        y91 h = this.V0.h(this.W0, list);
        if (h != null) {
            this.V0.k(h);
        }
    }

    @Override // net.metaquotes.channels.i, androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        this.V0 = (ja1) new androidx.lifecycle.f0(this).b(ja1.class);
        Bundle L = L();
        if (L != null && L.containsKey("INITIAL_LANGUAGE")) {
            this.W0 = L.getString("INITIAL_LANGUAGE");
        }
        this.V0.j().j(this, new zx1() { // from class: ga1
            @Override // defpackage.zx1
            public final void d(Object obj) {
                LanguageListFragment.this.R2((y91) obj);
            }
        });
        this.V0.i().j(this, new zx1() { // from class: ha1
            @Override // defpackage.zx1
            public final void d(Object obj) {
                LanguageListFragment.this.S2((List) obj);
            }
        });
        this.V0.g();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(za2.z, viewGroup, false);
    }

    @Override // net.metaquotes.channels.i, androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        J2(hb2.a1);
    }

    @Override // net.metaquotes.channels.i, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(ma2.U1);
        this.T0 = recyclerView;
        recyclerView.setAdapter(this.U0);
        e1.j(this.T0).c().a();
        this.U0.a0(new a());
    }
}
