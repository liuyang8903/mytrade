package net.metaquotes.metatrader4.ui.news.fragments;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ViewFlipper;
import defpackage.d82;
import defpackage.fu1;
import defpackage.jg2;
import defpackage.lm0;
import defpackage.ml1;
import defpackage.rr1;
import defpackage.u20;
import java.util.Iterator;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.NewsMessage;
import net.metaquotes.metatrader4.ui.common.EmptyDataStub;
import net.metaquotes.metatrader4.ui.news.fragments.NewsListFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class NewsListFragment extends c implements AdapterView.OnItemClickListener {
    private fu1 N0;
    private final Handler O0;
    private int P0;
    jg2 Q0;
    private ListView R0;
    private final d82 S0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements d82 {
        a() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (NewsListFragment.this.N0 != null && r0 != null && !r0.newsNeedFavorites()) {
                NewsListFragment.this.N0.notifyDataSetChanged();
            }
            NewsListFragment.this.V2();
            NewsListFragment.this.v2();
        }
    }

    public NewsListFragment() {
        super(2);
        this.P0 = -1;
        this.S0 = new a();
        this.O0 = new Handler();
    }

    private void S2(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("NewsPosition", i);
        this.Q0.b(ml1.j() ? R.id.content_right : R.id.content, R.id.nav_news_view, bundle, new rr1.a().g(R.id.nav_news_view, true).a());
    }

    private void U2(int i) {
        NewsMessage newsMessage;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || (newsMessage = (NewsMessage) this.N0.getItem(i)) == null) {
            return;
        }
        long c = this.N0.c();
        long j = newsMessage.a;
        if (c == j) {
            return;
        }
        r0.setReaded(j);
        if (ml1.j()) {
            this.N0.d(newsMessage.a);
        }
        S2(i);
        this.O0.postDelayed(new Runnable() { // from class: mu1
            @Override // java.lang.Runnable
            public final void run() {
                NewsListFragment.this.T2();
            }
        }, 500L);
    }

    @Override // defpackage.sc
    public void I2() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || this.N0 == null) {
            return;
        }
        if (r0.newsTotal() == this.G0.size()) {
            r0.newsDeleteAll();
        } else {
            Iterator it = this.G0.iterator();
            while (it.hasNext()) {
                r0.newsDelete(((Long) it.next()).longValue());
            }
        }
        if (this.G0.contains(Long.valueOf(this.N0.c()))) {
            U2(0);
        }
        this.G0.clear();
        T2();
        V2();
        O2(false);
    }

    @Override // defpackage.sc
    protected boolean K2() {
        return this.N0.getCount() != this.G0.size();
    }

    @Override // defpackage.sc
    protected void M2() {
        fu1 fu1Var = this.N0;
        if (fu1Var == null || fu1Var.getCount() == 0) {
            return;
        }
        if (K2()) {
            for (int i = 0; i < this.N0.getCount(); i++) {
                this.G0.add(Long.valueOf(this.N0.getItemId(i)));
            }
        } else {
            this.G0.clear();
        }
        this.N0.notifyDataSetChanged();
    }

    @Override // defpackage.sc
    protected boolean O2(boolean z) {
        if (!super.O2(z)) {
            return false;
        }
        this.G0.clear();
        fu1 fu1Var = this.N0;
        if (fu1Var == null) {
            return true;
        }
        fu1Var.f(z);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_news_list, viewGroup, false);
    }

    public final void T2() {
        fu1 fu1Var = this.N0;
        if (fu1Var != null) {
            fu1Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        ListView listView = this.R0;
        if (listView != null) {
            j2(listView);
        }
    }

    public void V2() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        View s0 = s0();
        if (r0 == null || s0 == null) {
            return;
        }
        ViewFlipper viewFlipper = (ViewFlipper) s0.findViewById(R.id.view_flipper);
        EmptyDataStub emptyDataStub = (EmptyDataStub) s0.findViewById(R.id.empty_data_stub);
        fu1 fu1Var = this.N0;
        int i = (fu1Var == null || fu1Var.getCount() <= 0) ? 0 : 1;
        if (i == 0) {
            emptyDataStub.h(r0.newsNeedFavorites() ? EmptyDataStub.a.s : EmptyDataStub.a.r);
        } else {
            emptyDataStub.g();
        }
        viewFlipper.setDisplayedChild(i);
        if (i == 0) {
            this.P0 = -1;
        } else if (this.P0 == -1) {
            this.P0 = 0;
        }
    }

    @Override // defpackage.sc, androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem == null) {
            return false;
        }
        if (menuItem.getItemId() != R.id.menu_news_categories) {
            return super.c1(menuItem);
        }
        this.Q0.d(R.id.content, R.id.nav_news_categories, null);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void g1(Menu menu) {
        MenuItem findItem = menu.findItem(R.id.menu_news_categories);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || findItem == null) {
            return;
        }
        findItem.setEnabled(r0.newsTotal() != 0);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        C2();
        A2(R.string.menu_news);
        fu1 fu1Var = this.N0;
        if (fu1Var != null) {
            fu1Var.notifyDataSetChanged();
            V2();
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.e((short) 5000, this.S0);
        }
        if (ml1.j()) {
            S2(this.P0);
        }
    }

    @Override // defpackage.sc, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        fu1 fu1Var = this.N0;
        if (fu1Var != null) {
            fu1Var.d(-2147483648L);
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.f((short) 5000, this.S0);
        }
    }

    @Override // defpackage.sc, defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        fu1 fu1Var = new fu1(R1(), this.G0);
        this.N0 = fu1Var;
        fu1Var.notifyDataSetChanged();
        ListView listView = (ListView) view.findViewById(R.id.content_list);
        this.R0 = listView;
        if (listView != null) {
            net.metaquotes.metatrader4.ui.a.l(listView).c().a();
            this.R0.setAdapter((ListAdapter) this.N0);
            O1(this.R0);
            this.R0.setOnItemClickListener(this);
        }
        V2();
        lm0.b.NEWS.e();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        NewsMessage newsMessage;
        if (net.metaquotes.metatrader4.terminal.a.r0() == null || (newsMessage = (NewsMessage) this.N0.getItem(i)) == null) {
            return;
        }
        if (J2()) {
            super.L2(newsMessage.a);
            this.N0.notifyDataSetChanged();
        } else {
            this.P0 = i;
            U2(i);
        }
    }

    @Override // defpackage.oc
    protected boolean p2() {
        return false;
    }

    @Override // defpackage.sc, defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (this.N0 != null && r0 != null) {
            MenuItem add = menu.add(0, R.id.menu_news_categories, 0, R.string.categories);
            add.setIcon(new u20(N()).d(R.drawable.ic_folder));
            add.setShowAsAction(6);
            add.setEnabled(r0.newsTotal() != 0);
        }
        fu1 fu1Var = this.N0;
        if (fu1Var == null || fu1Var.getCount() == 0) {
            return;
        }
        super.x2(menu, menuInflater);
    }
}
