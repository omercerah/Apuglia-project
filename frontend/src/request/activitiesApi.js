import apiClient from './apiConfig'

/**
 * @param {string[]} groupBy campi di aggregazione nell'ordine scelto, es. ['project', 'employee']
 * @returns {Promise<{ columns: string[], rows: object[] }>}
 */
export const fetchActivities = async (groupBy) => {
  const params = groupBy.length ? { groupBy: groupBy.join(',') } : {}

  try {
    const response = await apiClient.get('/activities', { params })
    return response.data
  } catch (error) {
    console.error('Error fetching activities:', error)
    throw error
  }
}
