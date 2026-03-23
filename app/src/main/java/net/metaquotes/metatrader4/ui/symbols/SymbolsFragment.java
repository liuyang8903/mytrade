package net.metaquotes.metatrader4.ui.symbols;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import defpackage.e62;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.channels.e1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.SymbolRecord;
import net.metaquotes.metatrader4.types.SymbolsGroupRecord;
import net.metaquotes.metatrader4.ui.symbols.SymbolsFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SymbolsFragment extends net.metaquotes.metatrader4.ui.symbols.c implements AdapterView.OnItemClickListener {
    private c J0;
    e62 M0;
    e1 N0;
    private a K0 = new a();
    private b L0 = null;
    private final e1.a O0 = new e1.a() { // from class: zk2
        @Override // net.metaquotes.channels.e1.a
        public final void a(String str) {
            SymbolsFragment.this.N2(str);
        }
    };

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class a extends AsyncTask {
        private SymbolsGroupRecord a;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List doInBackground(SymbolsGroupRecord... symbolsGroupRecordArr) {
            ArrayList arrayList = new ArrayList();
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            SymbolsGroupRecord symbolsGroupRecord = symbolsGroupRecordArr[0];
            this.a = symbolsGroupRecord;
            if (r0 != null && r0.symbolsGet(symbolsGroupRecord.m, (List<SymbolRecord>) arrayList, false)) {
                return arrayList;
            }
            Journal.add("Symbols", "Symbols base returned error, while trying to get symbols list");
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(List list) {
            if (list != null) {
                try {
                    SymbolsFragment.this.J0.clear();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        SymbolsFragment.this.J0.add((SymbolRecord) it.next());
                    }
                    SymbolsFragment symbolsFragment = SymbolsFragment.this;
                    symbolsFragment.Q2(symbolsFragment.J0, this.a.n);
                } catch (WindowManager.BadTokenException unused) {
                }
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            SymbolsFragment.this.Q2(null, null);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class b extends AsyncTask {
        private MQString a;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List doInBackground(String... strArr) {
            ArrayList arrayList = new ArrayList();
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            MQString mQString = new MQString();
            this.a = mQString;
            mQString.a(strArr[0]);
            if (r0 != null && r0.symbolsGet(this.a, (List<SymbolRecord>) arrayList, false)) {
                return arrayList;
            }
            Journal.add("Selected", "Symbols base returned error, while trying to find symbols list");
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(List list) {
            if (list != null && SymbolsFragment.this.y0()) {
                SymbolsFragment.this.J0.clear();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    SymbolsFragment.this.J0.add((SymbolRecord) it.next());
                }
                SymbolsFragment symbolsFragment = SymbolsFragment.this;
                symbolsFragment.P2(symbolsFragment.J0, SymbolsFragment.this.o0(R.string.search_result_for) + " " + this.a.toString());
            }
            this.a.e();
            SymbolsFragment.this.L0 = null;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            SymbolsFragment.this.Q2(null, null);
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class c extends ArrayAdapter {
        public c(Context context) {
            super(context, R.layout.record_symbol, R.id.symbol_name);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            if (view2 != null) {
                SymbolRecord symbolRecord = (SymbolRecord) getItem(i);
                TextView textView = (TextView) view2.findViewById(R.id.symbol_description);
                if (symbolRecord != null) {
                    textView.setText(symbolRecord.c);
                }
            }
            return view2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("SELECTED_FILTER", str);
        this.M0.d(R.id.content, R.id.nav_symbols, bundle);
    }

    private void O2(SymbolsGroupRecord symbolsGroupRecord) {
        AsyncTask.Status status = this.K0.getStatus();
        if (status == AsyncTask.Status.RUNNING) {
            this.K0.cancel(true);
            this.K0 = new a();
        } else if (status == AsyncTask.Status.FINISHED) {
            this.K0 = new a();
        }
        this.K0.execute(symbolsGroupRecord);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P2(ListAdapter listAdapter, String str) {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        ListView listView = (ListView) s0.findViewById(R.id.symbols_list);
        View findViewById = s0.findViewById(R.id.empty_content_mark);
        View findViewById2 = s0.findViewById(R.id.search_progress);
        if (findViewById != null && findViewById.isShown()) {
            findViewById.setVisibility(4);
        }
        if (listView != null) {
            listView.setAdapter(listAdapter);
        }
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        y2(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q2(ListAdapter listAdapter, String str) {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        ListView listView = (ListView) s0.findViewById(R.id.symbols_list);
        View findViewById = s0.findViewById(R.id.empty_content_mark);
        View findViewById2 = s0.findViewById(R.id.search_progress);
        if (findViewById != null && findViewById.isShown()) {
            findViewById.setVisibility(4);
        }
        if (listView != null) {
            listView.setAdapter(listAdapter);
        }
        if (findViewById2 != null) {
            findViewById2.setVisibility(listAdapter == null ? 0 : 8);
        }
        y2(str);
    }

    public void M2(String str) {
        if (this.L0 != null) {
            return;
        }
        b bVar = new b();
        this.L0 = bVar;
        bVar.execute(str);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_symbols, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_symbols_find) {
            return super.c1(menuItem);
        }
        FragmentActivity H = H();
        if (H == null) {
            return true;
        }
        H.startSearch(null, false, null, false);
        return true;
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        SymbolsGroupRecord symbolsGroupRecord;
        String str;
        super.l1();
        z2(R.string.add_symbol);
        C2();
        Bundle L = L();
        if (L != null) {
            symbolsGroupRecord = (SymbolsGroupRecord) L.getParcelable("SELECTED_FOLDER");
            str = L.getString("SELECTED_FILTER");
        } else {
            symbolsGroupRecord = null;
            str = null;
        }
        if (str == null) {
            if (symbolsGroupRecord != null) {
                O2(symbolsGroupRecord);
            }
        } else {
            y2(o0(R.string.search_result_for) + " " + str);
            M2(str);
        }
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.N0.a(this.O0);
        this.J0 = new c(H());
        ListView listView = (ListView) view.findViewById(R.id.symbols_list);
        if (listView != null) {
            listView.setOnItemClickListener(this);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        c cVar;
        SymbolRecord symbolRecord;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || (cVar = this.J0) == null || (symbolRecord = (SymbolRecord) cVar.getItem(i)) == null || !r0.selectedAdd(symbolRecord.a)) {
            return;
        }
        this.J0.remove(symbolRecord);
        if (this.J0.getCount() == 0) {
            this.M0.g(this);
        }
    }

    @Override // defpackage.jc
    public void w2(Menu menu, MenuInflater menuInflater) {
        MenuItem add = menu.add(0, R.id.menu_symbols_find, 1, R.string.search_symbols);
        add.setIcon(R.drawable.ic_menu_search);
        add.setShowAsAction(6);
    }
}
