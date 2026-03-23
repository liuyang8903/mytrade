package net.metaquotes.channels;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a51;
import defpackage.c12;
import defpackage.c51;
import defpackage.ij1;
import defpackage.l51;
import defpackage.oq1;
import defpackage.p12;
import defpackage.pq1;
import defpackage.x12;
import defpackage.yp1;
import java.util.List;
import net.metaquotes.channels.LanguageListFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class LanguageListFragment extends w1 {
    private RecyclerView T0;
    private final c51 U0 = new c51();
    private l51 V0;
    private String W0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements pq1 {
        a() {
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(a51 a51Var) {
            LanguageListFragment.this.V0.r(a51Var);
            ij1 o2 = NavHostFragment.o2(LanguageListFragment.this);
            Bundle L = LanguageListFragment.this.L();
            if (L != null) {
                o2.s(L.getInt("BACK_STACK_ENTRY")).m().f("language", a51Var);
            }
            o2.P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S2(a51 a51Var) {
        this.U0.b0(a51Var);
        RecyclerView recyclerView = this.T0;
        if (recyclerView != null) {
            recyclerView.m1(this.U0.W());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T2(List list) {
        this.U0.S(list);
        a51 o = this.V0.o(this.W0, list);
        if (o != null) {
            this.V0.r(o);
        }
    }

    @Override // net.metaquotes.channels.i, androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        this.V0 = (l51) new androidx.lifecycle.f0(this).b(l51.class);
        Bundle L = L();
        if (L != null && L.containsKey("INITIAL_LANGUAGE")) {
            this.W0 = L.getString("INITIAL_LANGUAGE");
        }
        this.V0.q().j(this, new yp1() { // from class: i51
            @Override // defpackage.yp1
            public final void d(Object obj) {
                LanguageListFragment.this.S2((a51) obj);
            }
        });
        this.V0.p().j(this, new yp1() { // from class: j51
            @Override // defpackage.yp1
            public final void d(Object obj) {
                LanguageListFragment.this.T2((List) obj);
            }
        });
        this.V0.m();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(p12.z, viewGroup, false);
    }

    @Override // net.metaquotes.channels.i, androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        K2(x12.a1);
    }

    @Override // net.metaquotes.channels.i, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(c12.Z1);
        this.T0 = recyclerView;
        recyclerView.setAdapter(this.U0);
        this.U0.a0(new a());
    }
}
