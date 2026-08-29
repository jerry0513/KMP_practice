import SwiftUI
import ComposeApp

struct DetailView: View {
    let viewModel: DetailViewModel
    let onBack: () -> Void

    var body: some View {
        NavigationStack {
            VStack(spacing: 20) {
                Text("Detail Screen")
                    .font(.largeTitle)
                Text("Native iOS SwiftUI")
                    .font(.headline)
                    .foregroundColor(.blue)
                
                Text(viewModel.text)
                    .padding()
            }
                .frame(maxWidth: .infinity, maxHeight: .infinity)
                .background(Color(.systemGroupedBackground))
                .toolbar {
                    ToolbarItem(placement: .topBarLeading) {
                        Button("Back") {
                            onBack()
                        }
                    }
                }
        }
    }
}
