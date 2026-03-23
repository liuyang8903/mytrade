package net.metaquotes.channels;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.c12;
import defpackage.fr;
import defpackage.gm1;
import defpackage.p12;
import defpackage.t92;
import defpackage.tt1;
import defpackage.ty1;
import defpackage.u02;
import defpackage.v10;
import defpackage.x12;
import defpackage.y92;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.ChatSearchFragment;
import net.metaquotes.channels.e1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatSearchFragment extends u1 implements View.OnClickListener, ty1, AdapterView.OnItemClickListener {
    private static int s2;
    private a b2;
    private RecyclerView c2;
    private ListView d2;
    private String e2;
    private View f2;
    private View g2;
    private b h2;
    private TabBar j2;
    tt1 l2;
    NotificationsBase m2;
    d2 n2;
    gm1 o2;
    t92 p2;
    e1 q2;
    private View[] i2 = new View[2];
    private boolean k2 = false;
    private final e1.a r2 = new e1.a() { // from class: py
        @Override // net.metaquotes.channels.e1.a
        public final void a(String str) {
            ChatSearchFragment.this.m4(str);
        }
    };

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class a extends q0 {
        private int w;
        private int x;
        private String y;

        public a(tt1 tt1Var) {
            super(null, null, ChatSearchFragment.this.H(), tt1Var, null, ChatSearchFragment.this.n2, ChatSearchFragment.this.D1, ChatSearchFragment.this.E1, ChatSearchFragment.this.F1, ChatSearchFragment.this.G1, ChatSearchFragment.this.L1, ChatSearchFragment.this.M1);
            this.w = 0;
            this.x = 0;
        }

        @Override // net.metaquotes.channels.q0
        protected Object S(int i, boolean z) {
            return i < this.x ? ChatSearchFragment.this.m2.getFiltered(i) : ChatSearchFragment.this.n2.V(i - r3);
        }

        @Override // net.metaquotes.channels.q0
        protected boolean U() {
            return ChatSearchFragment.this.S2();
        }

        @Override // net.metaquotes.channels.q0, androidx.recyclerview.widget.RecyclerView.h
        public int a() {
            return this.x + this.w;
        }

        public void d0() {
            String str = ChatSearchFragment.this.e2;
            this.y = str;
            if (str != null) {
                this.x = ChatSearchFragment.this.m2.filteredCount();
                this.w = (int) ChatSearchFragment.this.n2.U();
            } else {
                this.w = 0;
                this.x = 0;
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class b extends BaseAdapter {
        private static int r = 0;
        private static int s = 1;
        private static int t = 2;
        private final Context m;
        private List n;
        private List o;
        private final d2 p;
        private final NotificationsBase q;

        public b(Context context, d2 d2Var, NotificationsBase notificationsBase) {
            this.m = context;
            this.p = d2Var;
            this.q = notificationsBase;
            f(null);
            d(null);
        }

        private void a() {
            if (this.o == null || this.n == null) {
                return;
            }
            int i = 0;
            while (i < this.n.size()) {
                long j = ((ChatDialog) this.n.get(i)).id;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.o.size()) {
                        break;
                    }
                    if (((ChatDialog) this.o.get(i2)).id == j) {
                        this.n.remove(i);
                        i--;
                        break;
                    }
                    i2++;
                }
                i++;
            }
        }

        private View c(View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ((LayoutInflater) this.m.getSystemService("layout_inflater")).inflate(p12.X, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(c12.k4);
            if (textView != null) {
                textView.setText(x12.X0);
            }
            return view;
        }

        public void d(List list) {
            if (list == null) {
                this.n = new ArrayList();
            } else {
                this.n = list;
            }
            a();
            notifyDataSetInvalidated();
        }

        public void f(List list) {
            if (list == null) {
                this.o = new ArrayList();
            } else {
                this.o = list;
            }
            a();
            notifyDataSetInvalidated();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.n.size() + this.o.size() + ((this.n.size() <= 0 || this.o.size() <= 0) ? 0 : 1);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            if (i < this.o.size()) {
                return this.o.get(i);
            }
            int size = i - this.o.size();
            if (this.o.size() > 0) {
                if (size == 0) {
                    return null;
                }
                size--;
            }
            return this.n.get(size);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return (this.n.size() <= 0 || this.o.size() <= 0 || i != this.o.size()) ? i < this.o.size() ? r : s : t;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i);
            if (itemViewType == t) {
                return c(view, viewGroup);
            }
            ChatDialog chatDialog = (ChatDialog) getItem(i);
            fr frVar = view instanceof fr ? (fr) view : new fr(this.m, this.p, this.q);
            frVar.setUnreadMarkEnable(false);
            frVar.setData(chatDialog);
            frVar.h((itemViewType == r && i + 1 == this.o.size()) ? false : true);
            if (itemViewType == s) {
                frVar.setSubtitle(chatDialog.description);
            }
            return frVar;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }
    }

    private void k4() {
        boolean z;
        TabBar tabBar = this.j2;
        int selected = tabBar == null ? 0 : tabBar.getSelected();
        if (selected == 0) {
            a aVar = this.b2;
            z = aVar != null && aVar.a() > 0;
            this.g2.setVisibility(8);
            this.f2.setVisibility(z ? 8 : 0);
            this.c2.setVisibility(z ? 0 : 8);
            return;
        }
        if (selected == 1) {
            b bVar = this.h2;
            z = bVar != null && bVar.getCount() > 0;
            this.g2.setVisibility((this.k2 || z) ? 8 : 0);
            this.f2.setVisibility((!this.k2 || z) ? 8 : 0);
            this.c2.setVisibility((this.k2 && z) ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m4(String str) {
        this.e2 = str;
        Bundle bundle = new Bundle();
        bundle.putString("MESSAGES_FILTER", str);
        bundle.putInt("PAGE", this.j2.getSelected() == 0 ? 0 : 1);
        this.o2.d(c12.v0, c12.N2, bundle);
        n4(str);
    }

    private void n4(String str) {
        if (y0()) {
            this.m2.filter(str);
            this.n2.T(str);
            F2(o0(x12.N1) + " " + this.e2);
            this.b2.d0();
            this.b2.n();
            k4();
        }
    }

    private void o4(int i) {
        s2 = i;
        if (this.c2 == null || this.d2 == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            View[] viewArr = this.i2;
            if (i2 >= viewArr.length) {
                break;
            }
            View view = viewArr[i2];
            if (view != null) {
                view.setVisibility(i == i2 ? 0 : 8);
            }
            i2++;
        }
        if (i == 1) {
            this.k2 = false;
            this.n2.r(new y92(this.e2, this.d2.getId()));
        }
        k4();
    }

    @Override // net.metaquotes.channels.ChatFragmentOld, net.metaquotes.channels.p, net.metaquotes.channels.n
    public void D2(Menu menu, MenuInflater menuInflater) {
        MenuItem add = menu.add(0, c12.t2, 1, (CharSequence) null);
        add.setIcon(new v10(N()).c(u02.M));
        add.setShowAsAction(2);
    }

    @Override // net.metaquotes.channels.l, androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(p12.w, viewGroup, false);
    }

    @Override // defpackage.ty1
    public void a(int i, int i2, Object obj) {
        if (H() == null) {
            return;
        }
        l4();
        if (i == 0) {
            this.h2.notifyDataSetChanged();
            return;
        }
        if (i == 22) {
            this.k2 = true;
            this.h2.d((List) obj);
            k4();
        } else if (i == 29) {
            this.h2.f((List) obj);
            k4();
        } else if (i == 4 || i == 5) {
            this.b2.n();
            v3();
        }
    }

    @Override // net.metaquotes.channels.p, androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        FragmentActivity H = H();
        if (H == null) {
            return super.c1(menuItem);
        }
        if (menuItem.getItemId() != c12.t2) {
            return super.c1(menuItem);
        }
        H.startSearch(null, false, null, false);
        return true;
    }

    @Override // net.metaquotes.channels.ChatFragmentOld, net.metaquotes.channels.l, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        H();
        G2(x12.G1);
        l4();
        n4(this.e2);
        Publisher.subscribe(1020, this);
        TabBar tabBar = this.j2;
        o4(tabBar == null ? 0 : tabBar.getSelected());
    }

    public void l4() {
        if (this.j2 == null) {
            return;
        }
        if (this.n2.K0() == 2) {
            this.j2.setVisibility(8);
            this.j2.setSelected(0);
        } else if (this.p2.a()) {
            this.j2.setVisibility(8);
        } else {
            this.j2.setVisibility(0);
        }
    }

    @Override // net.metaquotes.channels.ChatFragmentOld, net.metaquotes.channels.l, net.metaquotes.channels.p, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(1020, this);
    }

    @Override // net.metaquotes.channels.ChatFragmentOld, net.metaquotes.channels.l, net.metaquotes.channels.p, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        this.q2.a(this.r2);
        Bundle L = L();
        if (L != null) {
            this.e2 = L.getString("MESSAGES_FILTER");
            s2 = L.getInt("PAGE", s2);
        }
        super.n1(view, bundle);
        this.h2 = new b(H(), this.n2, this.m2);
        this.b2 = new a(this.l2);
        this.c2 = (RecyclerView) view.findViewById(c12.G3);
        this.d2 = (ListView) view.findViewById(c12.S);
        this.f2 = view.findViewById(c12.d1);
        this.g2 = view.findViewById(c12.b2);
        this.i2[0] = view.findViewById(c12.a4);
        this.i2[1] = this.d2;
        this.j2 = (TabBar) view.findViewById(c12.d4);
        ListView listView = this.d2;
        if (listView != null) {
            listView.setAdapter((ListAdapter) this.h2);
            this.d2.setOnItemClickListener(this);
        }
        TabBar tabBar = this.j2;
        if (tabBar != null) {
            tabBar.setOnItemSelected(this);
            this.j2.setSelected(s2);
        }
        RecyclerView recyclerView = this.c2;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
            this.c2.setAdapter(this.b2);
        }
    }

    @Override // net.metaquotes.channels.ChatFragmentOld, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == c12.c4) {
            o4(0);
        } else if (id == c12.b4) {
            o4(1);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        b bVar = this.h2;
        Object item = bVar == null ? null : bVar.getItem(i);
        if (item instanceof ChatDialog) {
            ChatDialog chatDialog = (ChatDialog) item;
            this.n2.W0(chatDialog);
            if (this.n2.J(chatDialog.id) != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", chatDialog.id);
                this.o2.d(this.p2.a() ? c12.z0 : c12.v0, c12.M2, bundle);
            }
        }
    }
}
