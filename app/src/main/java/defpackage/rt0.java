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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class rt0 extends k {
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
    protected f00 Z;

    protected rt0(Object obj, View view, int i, ImageButton imageButton, RecyclerView recyclerView, LinearLayout linearLayout, View view2, Button button, RecyclerView recyclerView2, LinearLayout linearLayout2, EditText editText, View view3, ImageButton imageButton2, Toolbar toolbar, ChatTimeSpacer chatTimeSpacer) {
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
