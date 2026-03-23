package defpackage;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.databinding.k;
import androidx.recyclerview.widget.RecyclerView;
import net.metaquotes.channels.ChatTimeSpacer;
import net.metaquotes.channels.Toolbar;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class tp0 extends k {
    public final ImageButton N;
    public final RecyclerView O;
    public final LinearLayout P;
    public final View Q;
    public final Button R;
    public final RecyclerView S;
    public final LinearLayout T;
    public final EditText U;
    public final View V;
    public final ImageButton W;
    public final Toolbar X;
    public final ChatTimeSpacer Y;
    protected nz Z;

    protected tp0(Object obj, View view, int i, ImageButton imageButton, RecyclerView recyclerView, LinearLayout linearLayout, View view2, Button button, RecyclerView recyclerView2, LinearLayout linearLayout2, EditText editText, View view3, ImageButton imageButton2, Toolbar toolbar, ChatTimeSpacer chatTimeSpacer) {
        super(obj, view, i);
        this.N = imageButton;
        this.O = recyclerView;
        this.P = linearLayout;
        this.Q = view2;
        this.R = button;
        this.S = recyclerView2;
        this.T = linearLayout2;
        this.U = editText;
        this.V = view3;
        this.W = imageButton2;
        this.X = toolbar;
        this.Y = chatTimeSpacer;
    }
}
