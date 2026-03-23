package net.metaquotes.metatrader4.ui.objects;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.e62;
import defpackage.of1;
import defpackage.tl0;
import defpackage.u10;
import java.util.ArrayList;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.ObjectInfoLight;
import net.metaquotes.metatrader4.ui.objects.ObjectsFragment;
import net.metaquotes.metatrader4.ui.objects.i;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ObjectsFragment extends d {
    private final i N0;
    e62 O0;

    public ObjectsFragment() {
        super(2);
        this.N0 = new i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R2(int i, ObjectInfoLight objectInfoLight) {
        if (i == 0) {
            return;
        }
        if (I2()) {
            K2(i);
        } else if (objectInfoLight != null) {
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_OBJECT_NAME", objectInfoLight.b);
            NavHostFragment.o2(this).K(R.id.nav_object_info, bundle);
        }
    }

    private void S2(i iVar) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || iVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        r0.objectsInfoGet(arrayList);
        iVar.N(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T2(int i) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        if (!r0.objectSelect(i)) {
            throw new IllegalStateException("Illegal type of object: " + i);
        }
        tl0.a(i);
        r0.historyChartCursorMode(1000);
        if (of1.j()) {
            this.O0.c(this);
        } else {
            this.O0.i(R.id.nav_chart, false);
        }
    }

    @Override // defpackage.nc
    protected void H2() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            for (ObjectInfoLight objectInfoLight : this.N0.L()) {
                if (objectInfoLight != null) {
                    r0.c0(objectInfoLight.b);
                }
            }
            r0.b(3002);
        }
        S2(this.N0);
        this.N0.Q(i.c.NORMAL);
    }

    @Override // defpackage.nc
    protected boolean J2() {
        return this.N0.a() != this.N0.L().size();
    }

    @Override // defpackage.nc
    protected void L2() {
        if (this.N0.a() == 0) {
            return;
        }
        if (J2()) {
            this.N0.J();
        } else {
            this.N0.K();
        }
    }

    @Override // defpackage.nc
    protected boolean N2(boolean z) {
        if (!super.N2(z)) {
            return false;
        }
        this.N0.Q(z ? i.c.DELETE : i.c.NORMAL);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_object, viewGroup, false);
    }

    @Override // defpackage.nc, androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem != null && menuItem.getItemId() == R.id.add_object) {
            NavHostFragment.o2(this).J(R.id.nav_object_add);
            return true;
        }
        boolean c1 = super.c1(menuItem);
        if (c1) {
            this.N0.n();
        }
        return c1;
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        z2(R.string.objects_title);
        C2();
        S2(this.N0);
    }

    @Override // defpackage.nc, defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.N0.P(new i.f() { // from class: up1
            @Override // net.metaquotes.metatrader4.ui.objects.i.f
            public final void a(int i, ObjectInfoLight objectInfoLight) {
                ObjectsFragment.this.R2(i, objectInfoLight);
            }
        });
        this.N0.O(new i.e() { // from class: vp1
            @Override // net.metaquotes.metatrader4.ui.objects.i.e
            public final void a(int i) {
                ObjectsFragment.this.T2(i);
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        recyclerView.setAdapter(this.N0);
        recyclerView.h(new androidx.recyclerview.widget.f(recyclerView.getContext(), 1));
    }

    @Override // defpackage.nc, defpackage.jc
    public void w2(Menu menu, MenuInflater menuInflater) {
        super.w2(menu, menuInflater);
        MenuItem add = menu.add(0, R.id.add_object, 0, R.string.object_add_title);
        add.setIcon(new u10(R1()).d(R.drawable.ic_menu_add));
        add.setShowAsAction(2);
    }
}
