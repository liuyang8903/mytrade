package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.util.IllegalFormatException;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.types.NewsCategory;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class vn1 extends LinearLayout {
    private un1 m;
    private CheckBox n;
    private ListView o;
    private View p;

    public vn1(Context context) {
        super(context);
        this.n = null;
        this.o = null;
        this.p = null;
        a(context);
    }

    private void a(Context context) {
        a r0;
        this.p = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.fragment_news_categories, this);
        this.m = new un1(context);
        if (this.p == null || (r0 = a.r0()) == null) {
            return;
        }
        int newsFavoritesCount = r0.newsFavoritesCount();
        try {
            this.n = (CheckBox) this.p.findViewById(R.id.check_favorites);
            if (newsFavoritesCount > 0) {
                TextView textView = (TextView) this.p.findViewById(R.id.hint_favorites);
                this.n.setVisibility(0);
                textView.setText(context.getString(R.string.favorite_news_count, Integer.valueOf(newsFavoritesCount)));
            }
            ((TextView) this.p.findViewById(R.id.hint)).setText(context.getString(R.string.news_total, Integer.valueOf(this.m.c())));
        } catch (Resources.NotFoundException | NullPointerException | IllegalFormatException unused) {
        }
        ListView listView = (ListView) this.p.findViewById(R.id.content_list);
        this.o = listView;
        if (listView != null) {
            listView.setAdapter((ListAdapter) this.m);
        }
        b(r0.newsNeedFavorites());
    }

    public void b(boolean z) {
        View view = this.p;
        a r0 = a.r0();
        if (view == null || r0 == null) {
            return;
        }
        r0.newsShowFavorites(z);
        CheckBox checkBox = this.n;
        if (checkBox != null) {
            checkBox.setChecked(z);
        }
        CheckBox checkBox2 = (CheckBox) view.findViewById(R.id.check);
        if (checkBox2 != null) {
            checkBox2.setChecked(!z);
        }
        View findViewById = view.findViewById(R.id.list_title);
        if (findViewById != null) {
            findViewById.setVisibility(z ? 8 : 0);
        }
        ListView listView = this.o;
        if (listView != null) {
            listView.setVisibility(z ? 8 : 0);
            this.o.setEnabled(!z);
        }
    }

    public void c() {
        un1 un1Var = this.m;
        if (un1Var != null) {
            un1Var.notifyDataSetChanged();
        }
    }

    public List<NewsCategory> getCategories() {
        return this.m.a();
    }
}
