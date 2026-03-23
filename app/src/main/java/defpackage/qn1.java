package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Set;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.types.NewsMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class qn1 extends BaseAdapter {
    private final LayoutInflater m;
    private final int o;
    private final int p;
    private final int q;
    private final int r;
    private final int s;
    private final int u;
    private final Set v;
    private long n = -1;
    private final List t = new ArrayList();
    private boolean w = false;

    public qn1(Context context, Set set) {
        this.v = set;
        this.m = (LayoutInflater) context.getSystemService("layout_inflater");
        Resources resources = context.getResources();
        this.o = resources.getColor(R.color.list_item_base_color);
        this.p = resources.getColor(R.color.news_list_item_info_color);
        this.q = resources.getColor(R.color.transparent);
        this.r = resources.getColor(R.color.news_list_item_selected);
        this.s = resources.getColor(R.color.news_list_item_selected_text);
        this.u = a(resources);
        notifyDataSetChanged();
    }

    private int a(Resources resources) {
        Locale locale;
        Configuration configuration = resources.getConfiguration();
        if (configuration == null || (locale = configuration.locale) == null) {
            return 9;
        }
        try {
            return c81.g(c81.f(locale));
        } catch (MissingResourceException unused) {
            return 9;
        }
    }

    public long c() {
        return this.n;
    }

    public void d(long j) {
        this.n = j;
    }

    public void f(boolean z) {
        this.w = z;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.t.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return (i < 0 || i > this.t.size()) ? new NewsMessage(0L, "", "", 0L, false, false, 9) : this.t.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        NewsMessage newsMessage = (NewsMessage) getItem(i);
        if (newsMessage == null) {
            return 0L;
        }
        return newsMessage.a;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        NewsMessage newsMessage = (NewsMessage) getItem(i);
        if (view == null) {
            view = this.m.inflate(R.layout.record_news_message, viewGroup, false);
        }
        if (newsMessage == null) {
            return view;
        }
        if (newsMessage.a == this.n) {
            view.setBackgroundColor(this.r);
        } else {
            view.setBackgroundColor(this.q);
        }
        TextView textView = (TextView) view.findViewById(R.id.message);
        if (textView != null) {
            textView.setText(newsMessage.c);
            if (newsMessage.a == this.n) {
                textView.setTextColor(this.s);
            } else if (newsMessage.e) {
                textView.setTextColor(this.o);
            } else {
                textView.setTextColor(-7829368);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (!newsMessage.b.isEmpty()) {
            sb.append(newsMessage.b);
            sb.append(", ");
        }
        View findViewById = view.findViewById(R.id.favorite);
        if (findViewById != null) {
            findViewById.setVisibility(newsMessage.f ? 0 : 8);
        }
        sb.append(yn2.e(newsMessage.d));
        TextView textView2 = (TextView) view.findViewById(R.id.message_outer);
        if (textView2 != null) {
            if (newsMessage.a == this.n) {
                textView2.setTextColor(this.s);
            } else {
                textView2.setTextColor(this.p);
            }
            textView2.setText(sb);
        }
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.delete_checkbox);
        if (checkBox != null) {
            if (this.w) {
                checkBox.setVisibility(0);
                checkBox.setChecked(this.v.contains(Long.valueOf(newsMessage.a)));
                return view;
            }
            checkBox.setVisibility(8);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a r0 = a.r0();
        this.t.clear();
        if (r0 != null) {
            r0.newsGetByCategoriesOrFavorites(this.u, this.t);
        }
        super.notifyDataSetChanged();
    }
}
