package com.example.labnav42

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.labnav42.databinding.FragmentPageBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [PageFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class PageFragment : Fragment(), BottomNavHost {
    private var _binding: FragmentPageBinding? = null
    private val binding get() = _binding!!
    override val selectedNavItem: Int
        get() = requireArguments().getInt("NAV_ID")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPageBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val title = requireArguments().getString("TITLE") ?: "Untitled"
        binding.tvPage.text = "This is the $title page"
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    companion object {
        fun newInstance(title: String, navId: Int): PageFragment {
            return PageFragment().apply {
                arguments = Bundle().apply {
                    putString("TITLE", title)
                    putInt("NAV_ID", navId)
                }
            }
        }
    }
}