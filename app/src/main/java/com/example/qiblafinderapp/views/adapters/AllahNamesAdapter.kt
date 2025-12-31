import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.qiblafinderapp.R
import com.example.qiblafinderapp.models.Names99

class AllahNamesAdapter(private var names: List<Names99>) : RecyclerView.Adapter<AllahNamesAdapter.NamesViewHolder>() {

    class NamesViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val idTextView: TextView = itemView.findViewById(R.id.tvId) // Added for ID
        val arabicNameTextView: TextView = itemView.findViewById(R.id.tvArabicName)
        val englishNameTextView: TextView = itemView.findViewById(R.id.tvEnglishName)
        val urduNameTextView: TextView = itemView.findViewById(R.id.tvUrduName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NamesViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_name99, parent, false)
        return NamesViewHolder(view)
    }

    override fun onBindViewHolder(holder: NamesViewHolder, position: Int) {
        val name = names[position]
        holder.idTextView.text = (position + 1).toString() // Assuming position is the ID; adjust if necessary
        holder.arabicNameTextView.text = name.arabic
        holder.englishNameTextView.text = name.english
        holder.urduNameTextView.text = name.urdu
    }

    override fun getItemCount() = names.size

    fun updateNames(newNames: List<Names99>) {
        names = newNames
        notifyDataSetChanged()
    }
}
