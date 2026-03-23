package net.metaquotes.metatrader4.ui.symbols;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.SearchView;
import defpackage.e62;
import defpackage.qj0;
import defpackage.rk2;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.e1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.SymbolRecord;
import net.metaquotes.metatrader4.ui.symbols.SymbolsFoldersFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SymbolsFoldersFragment extends net.metaquotes.metatrader4.ui.symbols.b {
    private SearchView J0;
    private ExpandableListView K0;
    private d L0;
    private View M0;
    private View N0;
    e62 O0;
    e1 P0;
    private final e1.a Q0 = new e1.a() { // from class: vk2
        @Override // net.metaquotes.channels.e1.a
        public final void a(String str) {
            SymbolsFoldersFragment.this.O2(str);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface a {
        void a(String str);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class b extends AsyncTask {
        private final String a;

        b(String str) {
            this.a = str;
        }

        private List b(net.metaquotes.metatrader4.terminal.a aVar) {
            ArrayList arrayList = new ArrayList();
            if (aVar.symbolsGetGroups(arrayList)) {
                return rk2.b(arrayList);
            }
            return null;
        }

        private List d(net.metaquotes.metatrader4.terminal.a aVar, String str) {
            MQString mQString = new MQString();
            mQString.a(str);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean z = false;
            if (aVar.symbolsGetGroups(arrayList) && aVar.symbolsGet(mQString, (List<SymbolRecord>) arrayList2, false)) {
                z = true;
            }
            mQString.e();
            if (z) {
                return rk2.c(arrayList, arrayList2);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List doInBackground(Void... voidArr) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                return null;
            }
            String str = this.a;
            return (str == null || str.isEmpty()) ? b(r0) : d(r0, this.a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(List list) {
            SymbolsFoldersFragment.this.L0.c(list, SymbolsFoldersFragment.this.J0.getQuery());
            SymbolsFoldersFragment.this.L0.notifyDataSetChanged();
            SymbolsFoldersFragment.this.V2();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class c implements SearchView.OnQueryTextListener {
        private final a a;

        c(a aVar) {
            this.a = aVar;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            this.a.a(str);
            return true;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("SELECTED_FILTER", str);
        this.O0.d(R.id.content, R.id.nav_symbols, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean P2(ExpandableListView expandableListView, View view, int i, int i2, long j) {
        return U2(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Q2(ExpandableListView expandableListView, View view, int i, long j) {
        return T2(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R2(String str) {
        this.N0.setVisibility(0);
        new b(str).execute(new Void[0]);
    }

    private void S2() {
        R2(null);
    }

    private boolean T2(int i) {
        CharSequence query = this.J0.getQuery();
        int i2 = 0;
        if (query != null && query.length() != 0) {
            return false;
        }
        rk2 a2 = this.L0.a(i);
        if (!a2.c.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || !r0.symbolsGet(a2.a, (List<SymbolRecord>) arrayList, false)) {
            Journal.add("SymbolsList", "Symbols base returned error, while trying to get symbols list");
        }
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            a2.a((SymbolRecord) obj);
        }
        this.L0.notifyDataSetChanged();
        return true;
    }

    private boolean U2(int i, int i2) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        rk2 a2 = this.L0.a(i);
        SymbolRecord symbolRecord = (SymbolRecord) a2.c.get(i2);
        if (symbolRecord == null || r0 == null || !r0.K(symbolRecord.b)) {
            return false;
        }
        qj0.e("selected add", symbolRecord.b);
        r0.selectedSave();
        a2.c.remove(i2);
        this.L0.notifyDataSetChanged();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V2() {
        if (s0() == null) {
            return;
        }
        if (this.L0.isEmpty()) {
            this.K0.setVisibility(8);
            this.M0.setVisibility(0);
        } else {
            this.K0.setVisibility(0);
            int groupCount = this.L0.getGroupCount();
            for (int i = 0; i < groupCount; i++) {
                this.K0.expandGroup(i);
            }
            this.M0.setVisibility(8);
        }
        this.N0.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_symbols_folder, viewGroup, false);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        z2(R.string.add_symbol);
        C2();
        this.J0.setQuery("", true);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.P0.a(this.Q0);
        this.J0 = (SearchView) view.findViewById(R.id.search_view);
        this.M0 = view.findViewById(R.id.empty_content_mark);
        this.N0 = view.findViewById(R.id.search_progress);
        this.L0 = new d(R1());
        ExpandableListView expandableListView = (ExpandableListView) view.findViewById(R.id.list_view);
        this.K0 = expandableListView;
        expandableListView.setAdapter(this.L0);
        this.K0.setOnChildClickListener(new ExpandableListView.OnChildClickListener() { // from class: wk2
            @Override // android.widget.ExpandableListView.OnChildClickListener
            public final boolean onChildClick(ExpandableListView expandableListView2, View view2, int i, int i2, long j) {
                boolean P2;
                P2 = SymbolsFoldersFragment.this.P2(expandableListView2, view2, i, i2, j);
                return P2;
            }
        });
        this.K0.setOnGroupClickListener(new ExpandableListView.OnGroupClickListener() { // from class: xk2
            @Override // android.widget.ExpandableListView.OnGroupClickListener
            public final boolean onGroupClick(ExpandableListView expandableListView2, View view2, int i, long j) {
                boolean Q2;
                Q2 = SymbolsFoldersFragment.this.Q2(expandableListView2, view2, i, j);
                return Q2;
            }
        });
        this.J0.clearFocus();
        this.J0.setFocusableInTouchMode(true);
        this.J0.setOnQueryTextListener(new c(new a() { // from class: net.metaquotes.metatrader4.ui.symbols.f
            @Override // net.metaquotes.metatrader4.ui.symbols.SymbolsFoldersFragment.a
            public final void a(String str) {
                SymbolsFoldersFragment.this.R2(str);
            }
        }));
        S2();
    }
}
